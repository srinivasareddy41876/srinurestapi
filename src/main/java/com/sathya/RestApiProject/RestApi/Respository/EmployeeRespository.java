package com.sathya.RestApiProject.RestApi.Respository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sathya.RestApiProject.RestApi.Module.Employee;

@Repository

public interface EmployeeRespository extends JpaRepository<Employee,Long> {

}
