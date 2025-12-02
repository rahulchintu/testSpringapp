package org.rahul.service;

import org.rahul.dto.Employeedto;

import java.util.List;

public interface EmployeeService {
    Employeedto createEmployee(Employeedto emp);
    Employeedto getEmployeeById(Long id);
    List<Employeedto> getAllEmployees();
    Employeedto updateEmployee(Long id, Employeedto emp);
    void deleteEmployee(Long id);
}
