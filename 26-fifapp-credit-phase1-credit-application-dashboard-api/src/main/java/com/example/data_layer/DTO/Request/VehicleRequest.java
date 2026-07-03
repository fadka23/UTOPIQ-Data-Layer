package com.example.data_layer.DTO.Request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class VehicleRequest {
    private Long id;

    @NotBlank(message = "Nomor plat tidak boleh kosong")
    @Size(max = 20)
    private String plateNumber;

    @NotBlank(message = "Brand tidak boleh kosong")
    @Size(max = 50)
    private String brand;

    @NotBlank(message = "Model tidak boleh kosong")
    @Size(max = 50)
    private String model;

    @NotNull(message = "Tahun pembuatan tidak boleh kosong")
    @Min(1900)
    private Integer manufacturingYear;

    public VehicleRequest(Long id,
            @NotBlank(message = "Nomor plat tidak boleh kosong") @Size(max = 20) String plateNumber,
            @NotBlank(message = "Brand tidak boleh kosong") @Size(max = 50) String brand,
            @NotBlank(message = "Model tidak boleh kosong") @Size(max = 50) String model,
            @NotNull(message = "Tahun pembuatan tidak boleh kosong") @Min(1900) Integer manufacturingYear) {
        this.id = id;
        this.plateNumber = plateNumber;
        this.brand = brand;
        this.model = model;
        this.manufacturingYear = manufacturingYear;
    }

    public VehicleRequest() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Integer getManufacturingYear() {
        return manufacturingYear;
    }

    public void setManufacturingYear(Integer manufacturingYear) {
        this.manufacturingYear = manufacturingYear;
    }
}
