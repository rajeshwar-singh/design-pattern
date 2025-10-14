package org.example.factory.utility;

import org.example.factory.abstracrion.Employee;
import org.example.factory.service.AndroidDeveloper;
import org.example.factory.service.WebDeveloper;

public class EmployeeFactory{

    public static Employee getEmployee(String empType){
        if(empType.trim().equalsIgnoreCase("Android Developer")){
            return new AndroidDeveloper();
        }
        else if(empType.trim().equalsIgnoreCase("Web Developer")){
            return new WebDeveloper();
        }
        else{
            return null;
        }
    }
}
