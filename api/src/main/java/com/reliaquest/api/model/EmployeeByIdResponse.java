package com.reliaquest.api.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmployeeByIdResponse {

    private Employee employeeFoundById; // Must match mock server JSON
    private String status;
    private String error;

}
