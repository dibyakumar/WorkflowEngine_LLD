package com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine;

import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.Executors.StepExecutor;
import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.Executors.StepExecutorFactory;
import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.models.StepContext;
import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.util.ResultOfExecution;

import java.util.ListIterator;

public class WorkflowEngine {
    private final WorkflowContext context;

    public WorkflowEngine(WorkflowContext context) {
        this.context = context;
    }

    public void executeWorkflow() {
        if (context.getSteps() == null || context.getSteps().isEmpty()) {
            System.out.println("No steps to execute in the workflow.");
            return;
        }

        StepContext initialStepContext = context.getSteps().get(0);
        StepExecutor stepExecutor = StepExecutorFactory.getStepExecutor(initialStepContext.getStepType());
        if(null == stepExecutor)
            throw new IllegalArgumentException("No executor found for Initial step type: " + initialStepContext.getStepType());
        stepExecutor.execute(context,initialStepContext);

        ListIterator<ResultOfExecution> iterator = context.resultOfExecutions.listIterator(context.resultOfExecutions.size());
        while (iterator.hasPrevious()) {
            ResultOfExecution result = iterator.previous();
            if (result.isSuccess()) {
                System.out.println("Step executed successfully: " + result.getMessage());
            } else {
                System.out.println("Step execution failed: " + result.getMessage());
            }
        }

    }
}
