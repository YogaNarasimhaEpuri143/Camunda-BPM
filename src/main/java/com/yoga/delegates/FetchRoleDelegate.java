package com.yoga.delegates;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component
public class FetchRoleDelegate implements JavaDelegate {

    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {

        // Process Instance, Global Scope Variables, Business Key

        System.out.println("Coming from Java Delegate : FetchRole");
        delegateExecution.setVariable("userRoleFromDelegate", "Developer");
    }
}
