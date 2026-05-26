package com.codetiger.pipeline.repository;

import com.codetiger.pipeline.model.StageExecution;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StageExecutionRepository extends JpaRepository<StageExecution, Long> {
}
