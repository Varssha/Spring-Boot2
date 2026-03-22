package com.hulkhire.service;

import java.util.List;

import com.hulkhire.model.Employee;

public interface EmployeeService {

	
	Employee save(Employee emp);
	
	Employee getEmployee(Integer id);
	

	List<Employee> getEmployeesByDesig(String desig);

	void deleteEmployee(Integer id);
}
