package com.example.data_layer.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.data_layer.DTO.Request.VehicleRequest;
import com.example.data_layer.DTO.Response.VehicleResponse;
import com.example.data_layer.Entity.Vehicle;
import com.example.data_layer.common.NotFoundException;
import com.example.data_layer.dao.VehicleRepository;

@Service
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleServiceImpl(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public List<VehicleResponse> getAllVehicles() {
        return vehicleRepository.findAll().stream().map(this::convertToResponseDTO).collect(Collectors.toList());
    }

    public VehicleResponse getVehicleById(Long id) {
        return vehicleRepository.findById(id).map(this::convertToResponseDTO)
                .orElseThrow(() -> new NotFoundException("Vehicle dengan ID " + id + " tidak ditemukan"));
    }

    public VehicleResponse saveVehicle(VehicleRequest requestDTO) {
        Vehicle vehicle;
        if (requestDTO.getId() != null) {
            vehicle = vehicleRepository.findById(requestDTO.getId())
                    .orElseThrow(() -> new NotFoundException(
                            "Vehicle dengan ID " + requestDTO.getId() + " tidak ditemukan"));
        } else {
            vehicle = new Vehicle();
        }

        vehicle.setPlateNumber(requestDTO.getPlateNumber());
        vehicle.setBrand(requestDTO.getBrand());
        vehicle.setModel(requestDTO.getModel());
        vehicle.setManufacturingYear(requestDTO.getManufacturingYear());

        Vehicle savedVehicle = vehicleRepository.save(vehicle);
        return convertToResponseDTO(savedVehicle);
    }

    public void deleteVehicleById(Long id) {
        if (!vehicleRepository.existsById(id)) {
            throw new NotFoundException("Vehicle dengan ID " + id + " tidak ditemukan");
        }
        vehicleRepository.deleteById(id);
    }

    public VehicleResponse getVehicleByPlateNumber(String plateNumber) {
        return vehicleRepository.findByPlateNumberIgnoreCase(plateNumber).map(this::convertToResponseDTO)
                .orElseThrow(
                        () -> new NotFoundException("Vehicle dengan plat nomor " + plateNumber + " tidak ditemukan"));
    }

    private VehicleResponse convertToResponseDTO(Vehicle v) {
        return new VehicleResponse(v.getId(), v.getPlateNumber(), v.getBrand(), v.getModel(),
                v.getManufacturingYear(), v.getCreatedAt());
    }
}