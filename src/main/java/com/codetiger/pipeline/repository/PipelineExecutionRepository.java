package com.codetiger.pipeline.repository;

import com.codetiger.pipeline.model.PipelineExecution;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PipelineExecutionRepository extends JpaRepository<PipelineExecution, Long> {
    List<PipelineExecution> findByPipelineIdOrderByStartTimeDesc(Long pipelineId);
}
