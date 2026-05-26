document.addEventListener('DOMContentLoaded', () => {
    fetchPipelines();
});

let currentEventSource = null;
let currentStages = [];

async function fetchPipelines() {
    try {
        const response = await fetch('/api/pipelines');
        if (!response.ok) {
            // If API isn't ready or fails, inject mock data for visual showcase if needed
            throw new Error('Failed to fetch pipelines');
        }
        const pipelines = await response.json();
        renderPipelines(pipelines);
    } catch (error) {
        console.error(error);
        const container = document.getElementById('pipelines-container');
        container.innerHTML = `<div class="error-text">Failed to load pipelines from server. Ensure backend is running.</div>`;
    }
}

function renderPipelines(pipelines) {
    const container = document.getElementById('pipelines-container');
    container.innerHTML = '';
    
    pipelines.forEach(p => {
        const card = document.createElement('div');
        card.className = 'pipeline-card';
        card.innerHTML = `
            <h4>${p.name}</h4>
            <p>${p.description || 'Standard CI/CD Flow'}</p>
            <button class="trigger-btn" onclick="triggerPipeline(${p.id}, '${p.name}')">Launch Pipeline</button>
        `;
        container.appendChild(card);
    });
}

async function triggerPipeline(id, name) {
    appendLog(`> Initializing trigger for [${name}]...`, 'system');
    
    // Close existing SSE stream
    if (currentEventSource) {
        currentEventSource.close();
    }

    try {
        const response = await fetch(`/api/pipelines/${id}/trigger`, { method: 'POST' });
        const execution = await response.json();
        
        setupExecutionTracker(execution);
        connectToSSE(execution.id);
    } catch (error) {
        appendLog(`> ERROR: Failed to trigger pipeline.`, 'error');
    }
}

function setupExecutionTracker(execution) {
    document.getElementById('overall-status').className = `status-badge ${execution.status.toLowerCase()}`;
    document.getElementById('overall-status').textContent = execution.status;
    
    const tracker = document.getElementById('stage-tracker');
    tracker.innerHTML = '';
    
    currentStages = execution.stageExecutions || [];
    
    currentStages.forEach((stage, index) => {
        const stageEl = document.createElement('div');
        stageEl.className = `stage-item ${stage.status}`;
        stageEl.id = `stage-tracker-${stage.name}`;
        
        const shortType = stage.type.substring(0, 1); // B, T, D
        
        stageEl.innerHTML = `
            <div class="stage-icon">${shortType}</div>
            <div class="stage-name">${stage.name}</div>
        `;
        
        tracker.appendChild(stageEl);
        
        if (index < currentStages.length - 1) {
            const connector = document.createElement('div');
            connector.className = 'stage-connector';
            tracker.appendChild(connector);
        }
    });

    document.getElementById('terminal-output').innerHTML = '';
    appendLog(`> Execution #${execution.id} Queued. Connecting to stream...`, 'system');
}

function connectToSSE(executionId) {
    currentEventSource = new EventSource(`/api/executions/${executionId}/stream`);

    currentEventSource.addEventListener('INIT', (e) => {
        appendLog(`> [SSE] ${e.data}`, 'system');
    });

    currentEventSource.addEventListener('PIPELINE_STATUS', (e) => {
        const status = e.data.replace(/"/g, ''); // Clean quotes if present
        const badge = document.getElementById('overall-status');
        badge.className = `status-badge ${status.toLowerCase()}`;
        badge.textContent = status;
        
        if(status === 'PASSED') appendLog(`> Pipeline execution completed successfully!`, 'success');
        if(status === 'FAILED') appendLog(`> Pipeline execution FAILED.`, 'error');
        
        if (status === 'PASSED' || status === 'FAILED' || status === 'CANCELLED') {
            currentEventSource.close();
        }
    });

    currentEventSource.addEventListener('STAGE_STATUS', (e) => {
        appendLog(`[STATUS] ${e.data}`, 'info');
        // Extract stage name and status from message (e.g. "Stage Build status changed to RUNNING")
        const match = e.data.match(/Stage (.*?) status changed to (.*)/);
        if (match) {
            const stageName = match[1];
            const status = match[2];
            const stageEl = document.getElementById(`stage-tracker-${stageName}`);
            if (stageEl) {
                stageEl.className = `stage-item active ${status}`;
            }
        }
    });

    currentEventSource.addEventListener('STAGE_LOG', (e) => {
        appendLog(e.data, 'info');
    });

    currentEventSource.onerror = (e) => {
        appendLog(`> Stream disconnected.`, 'system');
        currentEventSource.close();
    };
}

function appendLog(message, type) {
    const term = document.getElementById('terminal-output');
    const line = document.createElement('div');
    line.className = `log-line ${type}`;
    line.textContent = message;
    term.appendChild(line);
    term.scrollTop = term.scrollHeight; // Auto-scroll
}
