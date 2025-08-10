package com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine;

import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.models.StepContext;
import com.dibya.tutorial.BehavioralDesignPattern.realworldProject.WorkflowAutomationEngine.util.ResultOfExecution;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WorkflowContext {

    private int cursor = -1;

    // will hold the result of execution of each step
    public final  List<ResultOfExecution> resultOfExecutions = new ArrayList<>();

    private  final List<StepContext> allStepContexts = new ArrayList<>();

    public Map<String, Object> contextData = new HashMap<>();

    public WorkflowContext(List<StepContext> allStepContexts) {
        this.allStepContexts.addAll(allStepContexts);
        cursor = 0;
    }

    public StepContext getNextStep(){
        if(cursor < allStepContexts.size()){
            return allStepContexts.get(cursor++);
        } else {
            return null; // No more steps to execute
        }
    }

    public List<StepContext> getSteps() {
        return allStepContexts;
    }



}
