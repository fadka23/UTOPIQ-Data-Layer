package com.example.data_layer.DTO.Response;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardGroupResponse {

    private String label;

    private Long applicationCount;

    private BigDecimal totalLoanAmount;

    
}