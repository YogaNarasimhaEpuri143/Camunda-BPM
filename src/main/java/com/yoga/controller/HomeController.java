package com.yoga.controller;

import org.camunda.bpm.engine.ProcessEngine;
import org.camunda.bpm.engine.ProcessEngines;
import org.camunda.bpm.engine.runtime.ProcessInstantiationBuilder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping(path = "/home")
    public String home(){
        return "Today is a very good day!";
    }

    @GetMapping(path = "/execute/{bpmn}")
    public String execute(@PathVariable(name="bpmn") String bpmn){

        ProcessEngine defaultProcessEngine = ProcessEngines.getDefaultProcessEngine();
        ProcessInstantiationBuilder processInstance = defaultProcessEngine.getRuntimeService().createProcessInstanceByKey(bpmn);

        String item = "Computer";
        processInstance.setVariable("item", item);
        processInstance.businessKey("execute-endpoint");

        processInstance.executeWithVariablesInReturn();

        return "BPMN has executed : " + bpmn;
    }
}
