package com.plexus.vdewdhe.employeemanagmenet.controllers;

import com.plexus.vdewdhe.employeemanagmenet.entities.Employee;
import com.plexus.vdewdhe.employeemanagmenet.services.EmployeeService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeService service;

    @PostMapping
    public ResponseEntity<Employee> addEmployee(@RequestBody Employee employee){
        Employee savedEmployee = service.addEmployee(employee);

        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    @GetMapping
    public List<Employee> getAllEmployees(){
        return service.getAllEmployees();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Integer id){
        Employee employee = service.getEmployeeById(id);
        if(employee == null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return ResponseEntity.ok(employee);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployeeById(@PathVariable Integer id){
        service.deleteEmployeeById(id);
        return "Employee with id : " + id + " is deleted successfully...";
    }

    @PutMapping("/{id}")
    public Employee updateEmployeeById(@PathVariable Integer id, @RequestBody Employee employee){
        return service.updateEmployeeById(id, employee);
    }

    @PatchMapping("/{id}")
    public Employee updatePartialEmployeeDataById(@PathVariable Integer id, @RequestBody Employee employee){
        return service.updatePartialEmployeeDataById(id, employee);
    }

}
