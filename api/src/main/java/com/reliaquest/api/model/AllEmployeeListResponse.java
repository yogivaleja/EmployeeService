package com.reliaquest.api.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import lombok.Data;

// @JsonInclude(JsonInclude.Include.NON_NULL)
// public record EmployeeResponse<T>(T data, Status status, String error) {
//
//    public static <T> EmployeeResponse<T> handledWith(T data) {
//        return new EmployeeResponse<>(data, Status.HANDLED, null);
//    }
//
//    public enum Status {
//        HANDLED("Successfully processed request."),
//        ERROR("Failed to process request.");
//
//        @JsonValue
//        @Getter
//        private final String value;
//
//        Status(String value) {
//            this.value = value;
//        }
//    }
// }
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AllEmployeeListResponse {

    private List<Employee> data; // Must match mock server JSON
    private String status;
    private String error;
}
