package org.rahul.mapper;

import org.rahul.Entity.Employee;
import org.rahul.dto.Employeedto;


public class EmployeeMapper {
    public static Employeedto mapToEmployeeDto(Employee employee) {
        return new Employeedto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail()
        );
    }
    public static Employee mapToEmployee(Employeedto employeedto) {
        return new Employee(
                employeedto.getId(),
                employeedto.getFirstName(),
                employeedto.getLastName(),
                employeedto.getEmail()
        );
    }
}
