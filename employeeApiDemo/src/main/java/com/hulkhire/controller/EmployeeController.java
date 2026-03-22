package com.hulkhire.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hulkhire.model.Employee;
import com.hulkhire.service.EmployeeService;
import com.hulkhire.serviceImpl.EmployeeServiceImpl;

@RestController
@RequestMapping("/v1/employees")
public class EmployeeController {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeServiceImpl.class);

	    @Autowired
	    private EmployeeService employeeService;
	    
	    @GetMapping("/test")
	    public String test() {
	    	
	        return "API Working";

	    }
	    
	    
	    @PostMapping
	    public Employee createEmployee(@RequestBody Employee employee) {
	        return employeeService.save(employee);
	    }
	   
	    
	    @GetMapping("/{id}")
	    public Employee getEmployee(@PathVariable Integer id) {

	        return employeeService.getEmployee(id);
	    }
	    
	    @GetMapping
	    public List<Employee> getEmployeesByDesig(@RequestParam String desig) {

	        return employeeService.getEmployeesByDesig(desig);
	    }
	    
	    
	    @DeleteMapping("/{id}")
	    public String deleteEmployee(@PathVariable Integer id) {

	        employeeService.deleteEmployee(id);

	        return "Employee deleted";
	    }
}
