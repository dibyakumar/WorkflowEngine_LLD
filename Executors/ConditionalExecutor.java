package com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.Executors;

import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.models.ConditionalExeStepContext;
import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.models.StepContext;
import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.util.ConditionalEvaluator;
import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.util.ResultOfExecution;
import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.WorkflowContext;

import java.util.List;

public class ConditionalExecutor extends StepExecutor {

    @Override
    public ResultOfExecution execute(WorkflowContext workflowContext,StepContext stepContext) {
        try {
            ConditionalExeStepContext conditionalExeStepContext = (ConditionalExeStepContext) stepContext;
            ConditionalEvaluator conditionalEvaluator = new ConditionalEvaluator(conditionalExeStepContext,workflowContext);
            if (conditionalEvaluator.evaluate()) {
                StepContext trueStep = conditionalExeStepContext.getTrueStep();
                StepExecutor stepExecutor = StepExecutorFactory.getStepExecutor(trueStep.getStepType());
                if(stepExecutor != null){
                    WorkflowContext trueStepContext = new WorkflowContext(List.of(trueStep));
                    stepExecutor.execute(trueStepContext,trueStep);
                    workflowContext.resultOfExecutions.addAll(trueStepContext.resultOfExecutions);
                }

            }else{
                StepContext falseStep = conditionalExeStepContext.getFalseStep();
                StepExecutor stepExecutor = StepExecutorFactory.getStepExecutor(falseStep.getStepType());
                if(stepExecutor != null){
                    WorkflowContext falseStepContext = new WorkflowContext(List.of(falseStep));
                    stepExecutor.execute(falseStepContext,falseStep);
                    workflowContext.resultOfExecutions.addAll(falseStepContext.resultOfExecutions);
                }
            }

            StepContext nextStepContext = workflowContext.getNextStep();
            if (nextStepContext != null) {
                StepExecutor nextStepExecutor = StepExecutorFactory.getStepExecutor(nextStepContext.getStepType());
                if (nextStepExecutor != null) {
                    workflowContext.resultOfExecutions.add(nextStepExecutor.execute(workflowContext,nextStepContext));
                }
            }
        }catch (Exception e) {
            return new ResultOfExecution(false, "Error evaluating condition: " + e.getMessage());
        }

        return new ResultOfExecution(true, "Conditional step executed successfully");
    }

}
