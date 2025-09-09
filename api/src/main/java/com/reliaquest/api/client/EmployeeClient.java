package com.reliaquest.api.client;

import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.EmployeeResponse;
import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "employeeClient", url = "http://localhost:8112/api/v1/employee")
public interface EmployeeClient {

    @GetMapping
    EmployeeResponse getAllEmployees();
}