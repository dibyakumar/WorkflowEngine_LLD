package com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.Executors;

import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.models.StepContext;
import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.util.ResultOfExecution;
import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.WorkflowContext;

import java.util.ArrayList;
import java.util.List;

public abstract class StepExecutor {
    private StepExecutor nextStep;

    public abstract ResultOfExecution execute(WorkflowContext workflowContext, StepContext stepContext);

    public void addNextStep(StepExecutor nextStep) {
        this.nextStep = nextStep;
    }

    public StepExecutor getNextStep() {
        return this.nextStep;
    }
}
