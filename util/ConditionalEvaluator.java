package com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.util;

import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.WorkflowContext;
import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.models.ConditionalExeStepContext;

public class ConditionalEvaluator {
    private final String condition;
    private final String leftValue;
    private final String rightValue;

    private final WorkflowContext workflowContext ;

    public ConditionalEvaluator(ConditionalExeStepContext context,WorkflowContext workflowContext) {
        this.condition = context.getCondition();
        this.leftValue = context.getLeftOperand();
        this.rightValue = context.getRightOperand();
        this.workflowContext = workflowContext;
    }

    public boolean evaluate() {
        if (leftValue == null || rightValue == null) {
            return false; // Handle missing values
        }
        Integer leftValue =  (Integer) workflowContext.contextData.get(this.leftValue);

        return switch (condition) {
            case "=" -> leftValue.equals(Integer.parseInt(rightValue));
            case "<>" -> !leftValue.equals(Integer.parseInt(rightValue));
            case ">" -> leftValue > Integer.parseInt(rightValue);
            case "<" -> leftValue < Integer.parseInt(rightValue);
            default -> throw new IllegalArgumentException("Unknown condition: " + condition);
        };
    }

    public String getCondition() {
        return condition;
    }


    public String getLeftOperand() {
        return leftValue;
    }


    public String getRightOperand() {
        return rightValue;
    }

}
