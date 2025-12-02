package org.rahul.service.Impl;

import org.rahul.Entity.Employee;
import org.rahul.Exception.ResponseNotFoundException;
import org.rahul.dto.Employeedto;
import org.rahul.mapper.EmployeeMapper;
import org.rahul.repo.EmployeeRepo;
import org.rahul.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;
import java.util.stream.Collectors;

@Service

public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
    private EmployeeRepo employeeRepo;

    @Override
    public Employeedto createEmployee(Employeedto emp) {
        Employee employee = EmployeeMapper.mapToEmployee(emp);
        Employee savedEmployee = employeeRepo.save(employee);
        return EmployeeMapper.mapToEmployeeDto(savedEmployee);
    }

    public Employeedto getEmployeeById(Long id) {
        Employee emp = employeeRepo.findById(id).orElseThrow(() -> new ResponseNotFoundException("Employee not found"));
        return EmployeeMapper.mapToEmployeeDto(emp);
    }
    public List<Employeedto> getAllEmployees() {
        List<Employee> emp = employeeRepo.findAll();
        return emp.stream().map((employee) -> EmployeeMapper.mapToEmployeeDto(employee))
                .collect(Collectors.toList());

    }

    public Employeedto updateEmployee(Long id, Employeedto emp) {
        Employee employee = employeeRepo.findById(id).orElseThrow(() -> new ResponseNotFoundException("Employee not found"+ id));
        employee.setFirstName(emp.getFirstName());
        employee.setLastName(emp.getLastName());
        employee.setEmail(emp.getEmail());
        return EmployeeMapper.mapToEmployeeDto(employeeRepo.save(employee));
    }

    public void deleteEmployee(Long id) {
        Employee employee = employeeRepo.findById(id).orElseThrow(() -> new ResponseNotFoundException("Employee not found"));
        employeeRepo.deleteById(id);
    }
}
