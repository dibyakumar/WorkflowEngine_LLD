package com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.Executors;

public class StepExecutorFactory {

    public static StepExecutor getStepExecutor(String stepType) {
        return switch (stepType) {
            case "EML" -> new EmailExecutor();
            case "CON" -> new ConditionalExecutor();
            case "API" -> new WebhookExecutor();
            default -> null;
        };
    }
}
