package com.workflow.workflow_engine.model;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/*
 * Represents a running workflow instance.
 */
@Entity
@Table(name = "executions")
@Getter
@Setter
public class Execution extends BaseEntity {

    /*
     * Workflow being executed
     */
    private String workflowId;

    /*
     * Version of workflow
     */
    private Integer workflowVersion;

    /*
     * Execution status
     * pending | in_progress | completed | failed
     */
    private String status;

    /*
     * JSON input data
     */
    @Column(columnDefinition = "TEXT")
    private String data;

    /*
     * Current step being executed
     */
    private String currentStepId;

    /*
     * Retry count
     */
    private Integer retries;

    /*
     * User who triggered execution
     */
    private String triggeredBy;
}