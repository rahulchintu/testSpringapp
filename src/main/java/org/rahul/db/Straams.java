package org.rahul.db;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.hibernate.internal.util.collections.ArrayHelper.forEach;

public class Straams {

    List<Employee> employees;
    SampleDB sampleDB;
    public Straams(){
        this.employees = (List) sampleDB.getEmployees();
    }
    public void runStreams(){

        //List employees with IT department
        List<Employee> it = employees.stream()
                .filter(emp -> emp.getDepartment().equalsIgnoreCase("IT"))
                .toList();

        System.out.println( it);

        //Employee names
        employees.stream()
                .map(emp -> emp.getName())
                .forEach(System.out::println);

        System.out.println( employees);

        List<Employee> salaries = employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .collect(Collectors.toList());
       salaries.forEach(System.out::println);
       System.out.println(".................");

       //employers salary greater than 90k

      List<Employee> salaryEmployees =  employees.stream()
                .filter(emp -> emp.getSalary() > 90000)
                .collect(Collectors.toList());
      System.out.println(salaryEmployees);

      //group by dept

        System.out.println(".................");
        Map<String, List<Employee>> collect =
                employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println(collect);



    }
}
