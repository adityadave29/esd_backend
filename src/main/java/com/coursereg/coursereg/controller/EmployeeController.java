package com.coursereg.coursereg.controller;

import com.coursereg.coursereg.mapped.Employee;
import com.coursereg.coursereg.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin("*")
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @GetMapping({"/api/employees/faculty", "/api/employees/faculty/"})
    public List<Employee> getFaculty() {
        return employeeRepository.findByTitle("Faculty");
    }
}
