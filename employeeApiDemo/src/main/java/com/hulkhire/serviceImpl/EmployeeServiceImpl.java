package com.hulkhire.serviceImpl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.hulkhire.exception.ResourceNotFoundException;
import com.hulkhire.model.Employee;
import com.hulkhire.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeServiceImpl.class);

	private Map<Integer, Employee> employeeMap = new HashMap<>();
    private Integer idCounter = 1;

@Override
public Employee save(Employee emp) {
	emp.setId(idCounter++);
    employeeMap.put(emp.getId(), emp);

    return emp;
}

@Override
public Employee getEmployee(Integer id) {
	// TODO Auto-generated method stub
      if(!employeeMap.containsKey(id)) {
		  logger.error("Employee with id {} not found", id);
		  throw new ResourceNotFoundException("Employee not found with id: " + id);
	  }
	 return employeeMap.get(id);
}

@Override
public List<Employee> getEmployeesByDesig(String desig) {
	// TODO Auto-generated method stub
	return employeeMap.values().stream()
			.filter(emp -> emp.getDesig().equalsIgnoreCase(desig))
			.toList();
}

@Override
public void deleteEmployee(Integer id) {
	employeeMap.remove(id);
	
}

}
