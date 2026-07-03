package com.example.data_layer.DTO.Request;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class CreditApplicationRequest {
    private Long id;

    @NotNull(message = "Customer ID tidak boleh kosong")
    private Long customerId;

    @NotNull(message = "Vehicle ID tidak boleh kosong")
    private Long vehicleId;

    @NotNull(message = "Branch ID tidak boleh kosong")
    private Long BranchId;

    @NotNull(message = "Jumlah pinjaman tidak boleh kosong")
    @DecimalMin(value = "0.0", inclusive = false, message = "Jumlah pinjaman harus lebih besar dari 0")
    private BigDecimal loanAmount;

    @NotNull(message = "Tenor bulan tidak boleh kosong")
    @Min(value = 1, message = "Tenor minimal adalah 1 bulan")
    private Integer tenorMonth;

    
    public CreditApplicationRequest(Long id, @NotNull(message = "Customer ID tidak boleh kosong") Long customerId,
    @NotNull(message = "Vehicle ID tidak boleh kosong") Long vehicleId,
    @NotNull(message = "Branch ID tidak boleh kosong") Long branchId,
    @NotNull(message = "Jumlah pinjaman tidak boleh kosong") @DecimalMin(value = "0.0", inclusive = false, message = "Jumlah pinjaman harus lebih besar dari 0") BigDecimal loanAmount,
    @NotNull(message = "Tenor bulan tidak boleh kosong") @Min(value = 1, message = "Tenor minimal adalah 1 bulan") Integer tenorMonth) {
        this.id = id;
        this.customerId = customerId;
        this.vehicleId = vehicleId;
        BranchId = branchId;
        this.loanAmount = loanAmount;
        this.tenorMonth = tenorMonth;
    }
    
    public CreditApplicationRequest() {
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

    public Long getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(Long vehicleId) {
        this.vehicleId = vehicleId;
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
}