package com.workflow.workflow_engine.repository;

import com.workflow.workflow_engine.model.Rule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

/*
 * Repository for Rule entity
 */
public interface RuleRepository extends JpaRepository<Rule, UUID> {

    /*
     * Get all rules for a step
     */
    List<Rule> findByStepIdOrderByPriorityAsc(String stepId);
}