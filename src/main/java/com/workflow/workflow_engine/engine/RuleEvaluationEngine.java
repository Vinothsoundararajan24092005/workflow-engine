package com.workflow.workflow_engine.engine;

import org.springframework.expression.Expression;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.stereotype.Component;

import java.util.Map;

/*
 * Evaluates rule conditions dynamically
 */
@Component
public class RuleEvaluationEngine {

    private final ExpressionParser parser = new SpelExpressionParser();

    /*
     * Evaluate condition against input data
     */
    public boolean evaluate(String condition, Map<String, Object> data) {

        try {

            Expression expression = parser.parseExpression(condition);

            Boolean result = expression.getValue(data, Boolean.class);

            return result != null && result;

        } catch (Exception e) {

            return false;
        }
    }
}