package org.rahul.db;
import java.util.*;

public class SampleDB {
    public static List<Employee> getEmployees() {
        return Arrays.asList(
                new Employee(1, "Alice", "IT", 70000, List.of("Java", "Spring")),
                new Employee(2, "Bob", "IT", 85000, List.of("Java", "AWS")),
                new Employee(3, "Charlie", "HR", 50000, List.of("Communication", "Recruitment")),
                new Employee(4, "David", "Finance", 90000, List.of("Excel", "Financial Modeling")),
                new Employee(5, "Eva", "IT", 95000, List.of("Microservices", "Docker")),
                new Employee(6, "Frank", "Finance", 60000, List.of("Accounting", "Excel"))
        );
    }
}