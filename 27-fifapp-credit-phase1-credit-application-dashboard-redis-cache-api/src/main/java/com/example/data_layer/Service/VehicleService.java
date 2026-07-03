package com.example.data_layer.Service;

import java.util.List;

import com.example.data_layer.DTO.Request.VehicleRequest;
import com.example.data_layer.DTO.Response.VehicleResponse;

public interface VehicleService {
    List<VehicleResponse> getAllVehicles();

    VehicleResponse getVehicleById(Long id);

    VehicleResponse saveVehicle(VehicleRequest requestDTO);

    void deleteVehicleById(Long id);

    VehicleResponse getVehicleByPlateNumber(String plateNumber);
}