package com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.models;

public class ConditionalExeStepContext implements StepContext {
    private String condition;
    private String leftOperand;
    private String rightOperand;

    private final StepContext trueStepContext;
    private final StepContext falseStepContext;

    public ConditionalExeStepContext(String condition, String leftOperand, String rightOperand, StepContext trueStepContext, StepContext falseStepContext) {
        this.condition = condition;
        this.leftOperand = leftOperand;
        this.rightOperand = rightOperand;
        this.trueStepContext = trueStepContext;
        this.falseStepContext = falseStepContext;
    }

    public StepContext getTrueStep() {
        return trueStepContext;
    }

    public StepContext getFalseStep() {
        return falseStepContext;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public String getLeftOperand() {
        return leftOperand;
    }

    public void setLeftOperand(String leftOperand) {
        this.leftOperand = leftOperand;
    }

    public String getRightOperand() {
        return rightOperand;
    }

    public void setRightOperand(String rightOperand) {
        this.rightOperand = rightOperand;
    }

    @Override
    public String getStepType() {
        return "CON";
    }
}
