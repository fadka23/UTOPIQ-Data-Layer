package com.example.data_layer.DTO.Response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CreditApplicationResponse {
    private Long id;
    private Long customerId;
    private String customerName;
    private Long vehicleId;
    private String vehicleModel;
    private Long BranchId;
    private BigDecimal loanAmount;
    private Integer tenorMonth;
    private String status;
    private LocalDateTime createdAt;

    
    public CreditApplicationResponse(Long id, Long customerId, String customerName, Long vehicleId, String vehicleModel,
        Long branchId, BigDecimal loanAmount, Integer tenorMonth, String status, LocalDateTime createdAt) {
            this.id = id;
            this.customerId = customerId;
            this.customerName = customerName;
            this.vehicleId = vehicleId;
            this.vehicleModel = vehicleModel;
            BranchId = branchId;
        this.loanAmount = loanAmount;
        this.tenorMonth = tenorMonth;
        this.status = status;
        this.createdAt = createdAt;
    }

    public CreditApplicationResponse() {
    }

    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getCustomerId() {
        return customerId;
    }
    
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
    
    public String getCustomerName() {
        return customerName;
    }
    
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    
    public Long getVehicleId() {
        return vehicleId;
    }
    
    public void setVehicleId(Long vehicleId) {
        this.vehicleId = vehicleId;
    }
    
    public String getVehicleModel() {
        return vehicleModel;
    }
    
    public void setVehicleModel(String vehicleModel) {
        this.vehicleModel = vehicleModel;
    }
    
    public Long getBranchId() {
        return BranchId;
    }
    
    public void setBranchId(Long branchId) {
        BranchId = branchId;
    }
    
    public BigDecimal getLoanAmount() {
        return loanAmount;
    }
    
    public void setLoanAmount(BigDecimal loanAmount) {
        this.loanAmount = loanAmount;
    }
    
    public Integer getTenorMonth() {
        return tenorMonth;
    }
    
    public void setTenorMonth(Integer tenorMonth) {
        this.tenorMonth = tenorMonth;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}