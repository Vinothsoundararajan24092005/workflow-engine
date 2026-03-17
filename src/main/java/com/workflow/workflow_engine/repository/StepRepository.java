package com.workflow.workflow_engine.repository;

import com.workflow.workflow_engine.model.Step;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

/*
 * Repository for Step table
 */
public interface StepRepository extends JpaRepository<Step, UUID> {

    /*
     * Find all steps belonging to a workflow
     */
    List<Step> findByWorkflowId(String workflowId);
}