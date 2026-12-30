package com.yoga.delegates;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;

public class FetchEmailDelegate implements JavaDelegate {

    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {

        // Process Instance, Global Scope Variables, Business Key

        System.out.println("Coming from Java Delegate : FetchEmail");
        System.out.println("UserIdInput in FetchEmail Delegate : " + delegateExecution.getVariable("userIdInput"));

        delegateExecution.setVariable("userEmailIdFromDelegate", "testuser@gmail.com");
    }
}
