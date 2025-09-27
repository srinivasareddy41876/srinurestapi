package com.sathya.RestApiProject.RestApi.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.RestApiProject.RestApi.Module.Employee;
import com.sathya.RestApiProject.RestApi.Services.EmployeeService;

import jakarta.validation.Valid;

@RequestMapping("/api/employee")
@RestController
public class EmployeeController {
@Autowired
EmployeeService employeeService;

	

@PostMapping("/save")
public ResponseEntity<Employee> saveEmployee(@RequestBody @Valid Employee employee)
{
	Employee savedEmployee=employeeService.SaveEmployeeData(employee);
	return ResponseEntity.status(HttpStatus.CREATED)
			             .header("info","date save successssfully")
			             .body(savedEmployee);
	
}
@GetMapping("/getall")
public ResponseEntity<List<Employee>> getEmployees() {
	List<Employee> employees =employeeService.getAllEmployee();
	return ResponseEntity.status(HttpStatus.OK)
                         .header("info","date retrive successssfully")
                         .body(employees);																																																																																								
	
	
}	
@DeleteMapping("/{id}")
public ResponseEntity<Void>deleteById(@PathVariable("id")Long id)
{
	return ResponseEntity.noContent().build();
	
}

@PutMapping("/{id}")
public ResponseEntity<Employee>updateEmployee(@PathVariable("id")Long id,@RequestBody Employee updateEmployeeDetails)
{
	Employee employee =employeeService.updateEmployeeById(id,updateEmployeeDetails);
			return ResponseEntity.status(HttpStatus.OK)
					             .header("info", "data updated successfully")
					             .body(employee);
	
}

@GetMapping("/{id}")
public ResponseEntity<Employee> getEmployeeById(@PathVariable("id") Long id){
	
	Employee employee = employeeService.getId(id);
	return ResponseEntity.ok(employee);
	
	
}
@PatchMapping("/{id}")
public ResponseEntity<Employee> updateEmpdetiles(@PathVariable("id") Long id ,@RequestBody Map<String,Object> updateSpecidetails ){
	
	
	Employee employee = employeeService.updateEmployeeById(id,updateSpecidetails );
	
	return ResponseEntity.status(HttpStatus.OK)
			.header("info", "data retervied Successfully")
			.body(employee);		
}
@PostMapping("/bulk")
public ResponseEntity<List>saveallEmployee(@RequestBody List<Employee>employees){
	
	List<Employee>saveemployees=employeeService.SaveEmployee(employees);
	return ResponseEntity.status(HttpStatus.CREATED)
			             .header("info", "data added Successfully")
		                 .body(employees);
	
}
@GetMapping("/count")
public ResponseEntity<Long> getCountEmployees(){
  Long employeesCount = employeeService.getAllCount();
	return ResponseEntity.status(HttpStatus.OK)
			             .header("info", "data all reterive successfully")
		                 .body(employeesCount);
	
	
	
}
@DeleteMapping("/deletall")
public ResponseEntity<Void> deleteAllDetails(){
	employeeService.deleteAllEmp();
	return ResponseEntity.noContent().build();
}

	
	
}










