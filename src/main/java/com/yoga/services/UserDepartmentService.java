package com.yoga.services;

import org.springframework.stereotype.Component;

@Component
public class UserDepartmentService {

    public String getDepartmentName(){
        System.out.println("Coming from getDepartmentName method inside class UserDepartmentService");
        return "Accounts";
    }
}
