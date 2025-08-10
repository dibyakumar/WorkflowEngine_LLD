package com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.models;

public class EmailExeStepContext implements StepContext {

    private String recipient;
    private String subject;
    private String body;

    public EmailExeStepContext(String recipient, String subject, String body) {
        this.recipient = recipient;
        this.subject = subject;
        this.body = body;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    @Override
    public String getStepType() {
        return "EML";
    }
}
