package com.example.lab5_q3.API;


import lombok.AllArgsConstructor;
import lombok.Data;
import org.apache.catalina.core.AprLifecycleListener;

@Data
@AllArgsConstructor
public class ApiResponse {
    private String message;
}
