package com.workflow.workflow_engine.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "rules")
@Getter
@Setter
public class Rule extends BaseEntity {

    /*
     * Step this rule belongs to
     */
    private String stepId;

    /*
     * Logical condition for rule evaluation
     */
    @Column(name = "rule_condition", columnDefinition = "TEXT")
    private String condition;

    /*
     * Next step to execute
     */
    private String nextStepId;

    /*
     * Rule priority
     * Lower number = higher priority
     */
    private Integer priority;
}