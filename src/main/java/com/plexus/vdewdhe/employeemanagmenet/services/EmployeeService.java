package com.plexus.vdewdhe.employeemanagmenet.services;

import com.plexus.vdewdhe.employeemanagmenet.entities.Employee;
import com.plexus.vdewdhe.employeemanagmenet.repositories.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository repo;

    public Employee addEmployee(Employee employee) {
        return repo.save(employee);
    }

    public List<Employee> getAllEmployees() {
        Iterable<Employee> employeesIterable =  repo.findAll();
        return (List<Employee>) employeesIterable;
    }

    public Employee getEmployeeById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public void deleteEmployeeById(Integer id) {
        repo.deleteById(id);
    }

    public Employee updateEmployeeById(Integer id, Employee employee) {
        Employee existingEmployee = repo.findById(id).orElse(null);
        if(existingEmployee == null) return null;

        existingEmployee.setName(employee.getName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setSalary(employee.getSalary());

        return repo.save(existingEmployee);
    }

    public Employee updatePartialEmployeeDataById(Integer id, Employee employee) {
        Employee existingEmployee = repo.findById(id).orElse(null);
        if(existingEmployee == null) return null;

        String name = employee.getName();
        String email = employee.getEmail();
        Double salary = employee.getSalary();
        LocalDate createdAt = employee.getCreatedAt();

        if(name != null)
            existingEmployee.setName(name);
        if(email != null)
            existingEmployee.setEmail(email);
        if(salary != null)
            existingEmployee.setSalary(salary);
        if(createdAt != null)
            existingEmployee.setCreatedAt(createdAt);


        return repo.save(existingEmployee);
    }
}
