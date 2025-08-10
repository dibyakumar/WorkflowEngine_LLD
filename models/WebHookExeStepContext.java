package com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.models;

public class WebHookExeStepContext implements StepContext {
    private String url;
    private String method;
    private String payload;

    public WebHookExeStepContext(String url, String method, String payload) {
        this.url = url;
        this.method = method;
        this.payload = payload;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }

    @Override
    public String getStepType() {
        return "API";
    }
}
