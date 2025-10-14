package org.example;

import org.example.factory.abstracrion.Employee;
import org.example.factory.utility.EmployeeFactory;
import org.example.factory.service.*;

public class Main {
    public static void main(String[] args) {

    Employee emp = EmployeeFactory.getEmployee("ANDROID DEVELOPER");
    System.out.println(emp.getSalary());

    emp = EmployeeFactory.getEmployee("Web Developer");
    System.out.println(emp.getSalary());
}
}
