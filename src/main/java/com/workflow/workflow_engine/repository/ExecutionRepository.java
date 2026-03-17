package com.workflow.workflow_engine.repository;

import com.workflow.workflow_engine.model.Execution;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/*
 * Repository for Execution entity
 */
public interface ExecutionRepository extends JpaRepository<Execution, UUID> {
}