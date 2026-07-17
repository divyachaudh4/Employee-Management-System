package com.soft.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;
@Entity
@Table(name = "employees")

public class Employee {
	
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @NotBlank(message = "Name is required")
	    @Column(nullable = false)
	    private String name;

	    @Email(message = "Invalid email")
	    @Column(nullable = false, unique = true)
	    private String email;

	    @NotBlank(message = "Department is required")
	    private String department;

	    @NotBlank(message = "Position is required")
	    private String position;

	    @Positive(message = "Salary must be positive")
	    private Double salary;

	    private LocalDate dateOfJoining;

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getDepartment() {
			return department;
		}

		public void setDepartment(String department) {
			this.department = department;
		}

		public String getPosition() {
			return position;
		}

		public void setPosition(String position) {
			this.position = position;
		}

		public Double getSalary() {
			return salary;
		}

		public void setSalary(Double salary) {
			this.salary = salary;
		}

		public LocalDate getDateOfJoining() {
			return dateOfJoining;
		}

		public void setDateOfJoining(LocalDate dateOfJoining) {
			this.dateOfJoining = dateOfJoining;
		}

		public Employee(Long id, @NotBlank(message = "Name is required") String name,
				@Email(message = "Invalid email") String email,
				@NotBlank(message = "Department is required") String department,
				@NotBlank(message = "Position is required") String position,
				@Positive(message = "Salary must be positive") Double salary, LocalDate dateOfJoining) {
			super();
			this.id = id;
			this.name = name;
			this.email = email;
			this.department = department;
			this.position = position;
			this.salary = salary;
			this.dateOfJoining = dateOfJoining;
		}

		public Employee() {
			super();
			// TODO Auto-generated constructor stub
		}
	    
	    
	}

