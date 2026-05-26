package com.codetiger.pipeline.engine;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
@Slf4j
public class SseService {

    private final Map<Long, List<SseEmitter>> emittersMap = new ConcurrentHashMap<>();

    public SseEmitter subscribe(Long executionId) {
        SseEmitter emitter = new SseEmitter(Long.MAX_VALUE); // Infinite timeout
        
        emittersMap.computeIfAbsent(executionId, k -> new CopyOnWriteArrayList<>()).add(emitter);

        emitter.onCompletion(() -> removeEmitter(executionId, emitter));
        emitter.onTimeout(() -> removeEmitter(executionId, emitter));
        emitter.onError(e -> removeEmitter(executionId, emitter));

        // Send an initial event to establish connection
        try {
            emitter.send(SseEmitter.event().name("INIT").data("Connected to execution stream: " + executionId));
        } catch (IOException e) {
            log.error("Error sending init event", e);
            removeEmitter(executionId, emitter);
        }

        return emitter;
    }

    public void emitEvent(Long executionId, String eventName, Object data) {
        List<SseEmitter> emitters = emittersMap.get(executionId);
        if (emitters != null) {
            List<SseEmitter> deadEmitters = new CopyOnWriteArrayList<>();
            emitters.forEach(emitter -> {
                try {
                    emitter.send(SseEmitter.event().name(eventName).data(data));
                } catch (IOException e) {
                    deadEmitters.add(emitter);
                }
            });
            emitters.removeAll(deadEmitters);
        }
    }

    private void removeEmitter(Long executionId, SseEmitter emitter) {
        List<SseEmitter> emitters = emittersMap.get(executionId);
        if (emitters != null) {
            emitters.remove(emitter);
            if (emitters.isEmpty()) {
                emittersMap.remove(executionId);
            }
        }
    }
}
