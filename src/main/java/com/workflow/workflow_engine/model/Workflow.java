package com.workflow.workflow_engine.model;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/*
 * Represents a workflow definition.
 * Example: Expense Approval Workflow
 */
@Entity
@Table(name = "workflows")
@Getter
@Setter
public class Workflow extends BaseEntity {

    /*
     * Name of workflow
     */
    private String name;

    /*
     * Version number for workflow
     * Used for versioning when workflow is updated
     */
    private Integer version;

    /*
     * Whether this workflow version is active
     */
    private Boolean isActive;

    /*
     * JSON schema describing input fields required
     * Example:
     * { "amount": "number", "country": "string" }
     */
    @Column(columnDefinition = "TEXT")
    private String inputSchema;

    /*
     * The first step ID when workflow starts
     */
    private String startStepId;
    @Lob
    @Column(columnDefinition = "TEXT")
    private String nodesJson;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String edgesJson;

}