package com.sathya.RestApiProject.RestApi.Services;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sathya.RestApiProject.RestApi.Module.Employee;
import com.sathya.RestApiProject.RestApi.Respository.EmployeeRespository;

@Service

public class EmployeeService {
@Autowired	
EmployeeRespository employeeRepository;

	public Employee SaveEmployeeData(Employee employee) {
		Employee employees = employeeRepository.save(employee);
		return employees;
			
		
	}

	public List<Employee> getAllEmployee() {
		
		List<Employee> employees = employeeRepository.findAll();
		
		return employees;
	
	}
	
	
public void deleteEmployeeByid	(Long id) {
	if(employeeRepository.existsById(id)) {
		employeeRepository.deleteById(id);
		
	}
	else {
		throw new RuntimeException("the data is not present");
	}

	 
 }

public Employee updateEmployeeById(Long id, Employee updateEmployeeDetails) {
	Optional<Employee>optionalEmployee = employeeRepository.findById(id);
	  Employee existingemp = optionalEmployee.orElseThrow(() -> new RuntimeException("Employee not found" + id));
      
      //update the existing employee with new update details  
        
        existingemp.setName(updateEmployeeDetails.getName());
        existingemp.setSalary(updateEmployeeDetails.getSalary());
        existingemp.setDept(updateEmployeeDetails.getDept());
        existingemp.setGender(updateEmployeeDetails.getGender());
        
        //save the updated data
       return employeeRepository.save(existingemp);
}
public Employee getId(Long id) {
	
	Optional<Employee> optionalEmp = employeeRepository.findById(id);
	 return optionalEmp.orElseThrow(() -> new RuntimeException("the map with"+id+"not available"));
	 
	
}
public Employee updateEmployeeById(Long id, Map<String, Object> updateSpecidetails) {
	Optional<Employee> optionemployee = employeeRepository.findById(id);
Employee existingEmp = optionemployee . orElseThrow(() -> new RuntimeException( "emp not found with given id"));
        updateSpecidetails.forEach((K,v) ->{
        	switch (K) {
			case "name": existingEmp.setName((String) v);
			                break;
			case "salary":  existingEmp.setSalary((Double) v);
			                break;
		    case "department": existingEmp.setDept((String) v);
			                break;
		    case "General":  existingEmp.setGender((String) v);
		                   break;
		   default: throw new IllegalArgumentException("Ausumens is illegues");
        	}
        	
		
        }
        	
        		);  
   return employeeRepository.save(existingEmp);    
}

public List<Employee> SaveEmployee(List<Employee> employees) {
	List<Employee>employee= employeeRepository.saveAll(employees);
	return employees;
	

}
public Long  getAllCount() {
	long employee = employeeRepository.count();
	return employee;
	
			
	
}

public void deleteAllEmp() {
	employeeRepository.deleteAll();
	
}


}
