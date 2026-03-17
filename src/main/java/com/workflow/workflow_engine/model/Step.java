package com.workflow.workflow_engine.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/*
 * A workflow contains multiple steps.
 * Example:
 * Manager Approval
 * Finance Notification
 */
@Entity
@Table(name = "steps")
@Getter
@Setter
public class Step extends BaseEntity {

    /*
     * The workflow this step belongs to
     */
    private String workflowId;

    /*
     * Step name
     */
    private String name;

    /*
     * Type of step
     * task | approval | notification
     */
    private String stepType;

    /*
     * Default execution order
     */
    private Integer stepOrder;

    /*
     * Additional metadata for the step
     * Example:
     * assignee_email
     * notification_channel
     */
    @Column(columnDefinition = "TEXT")
    private String metadata;
}