package com.soft.service;

import org.springframework.data.domain.*;
import com.soft.dto.EmployeeRequest;
import com.soft.dto.EmployeeResponse;
import com.soft.entity.Employee;
import com.soft.repository.EmployeeRepository;
import com.soft.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService{

	 @Autowired
	    private EmployeeRepository employeeRepository;

	
	@Override
	public EmployeeResponse saveEmployee(EmployeeRequest request) {
		if (employeeRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Employee email already exists");
        }

        Employee employee = new Employee();
        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setDepartment(request.getDepartment());
        employee.setPosition(request.getPosition());
        employee.setSalary(request.getSalary());
        employee.setDateOfJoining(request.getDateOfJoining());

        Employee saved = employeeRepository.save(employee);

        return mapToResponse(saved);
	}

	@Override
	public EmployeeResponse updateEmployee(Long id, EmployeeRequest request) {
		 Employee employee = employeeRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Employee not found"));

	        employee.setName(request.getName());
	        employee.setEmail(request.getEmail());
	        employee.setDepartment(request.getDepartment());
	        employee.setPosition(request.getPosition());
	        employee.setSalary(request.getSalary());
	        employee.setDateOfJoining(request.getDateOfJoining());

	        Employee updated = employeeRepository.save(employee);

	        return mapToResponse(updated);
	}

	@Override
	public EmployeeResponse getEmployeeById(Long id) {
		 Employee employee = employeeRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Employee not found"));

	        return mapToResponse(employee);
	}

	@Override
	public Page<EmployeeResponse> getAllEmployees(int page, int size, String sortBy) {
		 Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));

	        return employeeRepository.findAll(pageable)
	                .map(this::mapToResponse);
	}

	@Override
	public void deleteEmployee(Long id) {
		if (!employeeRepository.existsById(id)) {
            throw new RuntimeException("Employee not found");
        }

        employeeRepository.deleteById(id);
		
	}
	
	 private EmployeeResponse mapToResponse(Employee employee) {

	        EmployeeResponse response = new EmployeeResponse();

	        response.setId(employee.getId());
	        response.setName(employee.getName());
	        response.setEmail(employee.getEmail());
	        response.setDepartment(employee.getDepartment());
	        response.setPosition(employee.getPosition());
	        response.setSalary(employee.getSalary());
	        response.setDateOfJoining(employee.getDateOfJoining());

	        return response;
	    }

}
