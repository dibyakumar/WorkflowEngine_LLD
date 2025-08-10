package com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine;

import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.models.ConditionalExeStepContext;
import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.models.EmailExeStepContext;
import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.models.StepContext;
import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.models.WebHookExeStepContext;

import java.util.List;

public class WorkFlowAutomationEngine {
    public static void main(String[] args) {
        StepContext webHookStepContext = new WebHookExeStepContext("https://api.example.com/endpoint", "POST", "{\"key\":\"value\"}");
        StepContext emailStepContext = new EmailExeStepContext("DibyaKumar@Gmail.com", "Test Subject", "This is a test email body.");
        StepContext conditionalStepContext = new ConditionalExeStepContext("<>", "checkAmount", "19", webHookStepContext, emailStepContext);
        // create a workflow context
        WorkflowContext context = new WorkflowContext(List.of(webHookStepContext, emailStepContext,conditionalStepContext));

        WorkflowEngine workflowEngine = new WorkflowEngine(context);

        workflowEngine.executeWorkflow();
    }
}
