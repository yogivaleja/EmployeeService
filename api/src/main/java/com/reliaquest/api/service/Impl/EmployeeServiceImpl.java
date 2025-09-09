package com.reliaquest.api.service.Impl;

import com.reliaquest.api.client.EmployeeClient;
import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.EmployeeResponse;
import com.reliaquest.api.service.EmployeeService;
import java.util.Collections;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeClient employeeClient;

    @Override
    public List<Employee> getAllEmployees() {
        EmployeeResponse<List<Employee>> response = employeeClient.getAllEmployees();
        if (response != null && response.status() == EmployeeResponse.Status.HANDLED) {
            return response.data();
        }
        return Collections.emptyList();
    }
}
