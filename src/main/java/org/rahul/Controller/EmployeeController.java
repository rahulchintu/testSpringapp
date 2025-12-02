package org.rahul.Controller;

import jakarta.servlet.http.HttpServletRequest;
import org.rahul.Entity.Employee;
import org.rahul.dto.Employeedto;
import org.rahul.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;
    @GetMapping("/")
    public String sessionId(HttpServletRequest request) {
        return request.getSession().getId();
    }
    @GetMapping("/csrf-token")
    public CsrfToken login(HttpServletRequest request) {
        return (CsrfToken) request.getAttribute("_csrf");
    }
    @PostMapping
    public ResponseEntity<Employeedto> createEmployee(@RequestBody Employeedto employeedto) {
        Employeedto savedEmployee = employeeService.createEmployee(employeedto);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }
    @GetMapping("{id}")
    public ResponseEntity<Employeedto> getEmployeeById(@PathVariable("id") Long id) {
        Employeedto employeedto = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(employeedto);
    }
    @GetMapping
    public ResponseEntity<List<Employeedto>> getAllEmployees() {
        List<Employeedto> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }
    @PostMapping("{id}")
    public ResponseEntity<Employeedto> updateEmployee(@PathVariable("id") Long id ,@RequestBody Employeedto employeedto) {
        Employeedto employee = employeeService.updateEmployee(id,employeedto);
        return ResponseEntity.ok(employee);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable("id") Long id) {
            employeeService.deleteEmployee(id);
            return ResponseEntity.ok("Employee deleted Successfully");
    }

}
