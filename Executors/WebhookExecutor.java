package com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.Executors;

import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.models.StepContext;
import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.models.WebHookExeStepContext;
import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.util.ResultOfExecution;
import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.WorkflowContext;

public class WebhookExecutor extends StepExecutor{
    @Override
    public ResultOfExecution execute(WorkflowContext workflowContext,StepContext stepContext) {
        WebHookExeStepContext step = (WebHookExeStepContext)stepContext;
        workflowContext.contextData.put("checkAmount", 10);

        StepContext nextStepContext = workflowContext.getNextStep();
        if (nextStepContext != null) {
            StepExecutor stepExecutor = StepExecutorFactory.getStepExecutor(nextStepContext.getStepType());
            if(stepExecutor != null){
                workflowContext.resultOfExecutions.add(stepExecutor.execute(workflowContext,nextStepContext));
            }
        }
        return new ResultOfExecution(true, "Webhook executed successfully with URL: " + step.getUrl());
    }
}
