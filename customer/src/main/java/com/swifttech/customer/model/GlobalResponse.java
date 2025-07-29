package com.swifttech.customer.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class GlobalResponse {
    private Object data;
    private String message;
}
