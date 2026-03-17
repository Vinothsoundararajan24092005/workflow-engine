package com.workflow.workflow_engine.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/*
 * Stores execution logs for each step
 */
@Entity
@Table(name = "execution_logs")
@Getter
@Setter
public class ExecutionLog extends BaseEntity {

    /*
     * Execution this log belongs to
     */
    private String executionId;

    /*
     * Step executed
     */
    private String stepId;

    /*
     * Rule evaluated
     */
    private String ruleEvaluated;

    /*
     * Next step chosen
     */
    private String nextStepId;

    /*
     * Execution status
     */
    private String status;

    /*
     * Additional message
     */
    private String message;
}