package com.workflow.workflow_engine.repository;
import com.workflow.workflow_engine.model.Workflow;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/*
 * Repository layer for Workflow table
 */
public interface WorkflowRepository extends JpaRepository<Workflow, UUID> {
}