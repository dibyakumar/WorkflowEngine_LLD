package com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.Executors;

import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.models.EmailExeStepContext;
import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.models.StepContext;
import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.util.ResultOfExecution;
import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.WorkflowContext;

public class EmailExecutor extends StepExecutor {

    @Override
    public ResultOfExecution execute(WorkflowContext workflowContext, StepContext stepContext) {
        EmailExeStepContext step = (EmailExeStepContext)stepContext;
        StepContext nextStepContext = workflowContext.getNextStep();
        if (nextStepContext != null) {
            StepExecutor stepExecutor = StepExecutorFactory.getStepExecutor(nextStepContext.getStepType());
            if(stepExecutor != null){
                workflowContext.resultOfExecutions.add(stepExecutor.execute(workflowContext,nextStepContext));
            }
        }
        return new ResultOfExecution(true, "Email sent successfully to: " + step.getRecipient() +
                " with subject: " + step.getSubject() + " and body: " + step.getBody());
    }
}
