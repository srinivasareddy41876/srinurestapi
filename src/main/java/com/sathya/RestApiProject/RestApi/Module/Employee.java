package com.sathya.RestApiProject.RestApi.Module;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@EqualsAndHashCode
@Entity
	public class Employee {
@Id
@GeneratedValue(strategy = GenerationType.AUTO)
	    @NotBlank (message = "Name is required")
	    @Size(min = 2, max = 50, message = "Name should be between 2 and 50 characters")
	    private String name;

	    @Positive(message = "Salary must be greater than 0")
	    private double salary;

	    @NotBlank(message = "Department is required")
	    @Size(max = 30, message = "Department name should not exceed 30 characters")
	    private String dept;

	    @NotBlank(message = "Gender is required")
	    @Pattern(regexp = "Male|Female|Other", message = "Gender must be Male, Female, or Other")
	    private String gender;
	}

    
    