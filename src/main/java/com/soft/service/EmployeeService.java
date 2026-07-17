package com.soft.service;
import org.springframework.data.domain.Page;
import com.soft.dto.*;

public interface EmployeeService {

	EmployeeResponse saveEmployee(EmployeeRequest request);

    EmployeeResponse updateEmployee(Long id, EmployeeRequest request);

    EmployeeResponse getEmployeeById(Long id);

    Page<EmployeeResponse> getAllEmployees(int page, int size, String sortBy);

    void deleteEmployee(Long id);
}
