package com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.util;

import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.Executors.StepExecutor;
import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.WorkflowContext;

public class ResultOfExecution {
    private boolean success;
    private String message;

    public ResultOfExecution(boolean success, String message) {
        this.success = success;
        this.message = message;
    }


    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "ResultOfExecution{" +
                "success=" + success +
                ", message='" + message + '\'' +
                '}';
    }
}
