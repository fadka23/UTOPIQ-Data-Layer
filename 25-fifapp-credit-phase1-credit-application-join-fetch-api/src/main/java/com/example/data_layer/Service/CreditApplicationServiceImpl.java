package com.example.data_layer.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.data_layer.DTO.Request.CreditApplicationRequest;
import com.example.data_layer.DTO.Response.CreditApplicationResponse;
import com.example.data_layer.DTO.Response.CreditApplicationSummaryResponse;
import com.example.data_layer.Entity.CreditApplication;
import com.example.data_layer.Entity.Customer;
import com.example.data_layer.Entity.Vehicle;
import com.example.data_layer.common.NotFoundException;
import com.example.data_layer.dao.CreditApplicationRepository;
import com.example.data_layer.dao.CustomerRepository;
import com.example.data_layer.dao.VehicleRepository;

@Service
@Transactional(readOnly = true)
public class CreditApplicationServiceImpl implements CreditApplicationService {

    private final CreditApplicationRepository creditApplicationRepository;
    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;

    public CreditApplicationServiceImpl(CreditApplicationRepository creditApplicationRepository,
            CustomerRepository customerRepository, VehicleRepository vehicleRepository) {
        this.creditApplicationRepository = creditApplicationRepository;
        this.customerRepository = customerRepository;
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    public List<CreditApplicationResponse> getAllApplications(String status) {
        List<CreditApplication> applications;

        if (status != null && !status.trim().isEmpty()) {
            applications = creditApplicationRepository.findByStatusWithCustomerAndVehicle(status);
        } else {
            applications = creditApplicationRepository.findAllWithCustomerAndVehicle();
        }

        return applications.stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CreditApplicationResponse getApplicationById(Long id) {
        return creditApplicationRepository.findById(id)
                .map(this::convertToResponseDTO)
                .orElseThrow(() -> new NotFoundException("Pengajuan kredit dengan ID " + id + " tidak ditemukan"));
    }

    @Override
    public CreditApplicationResponse saveApplication(CreditApplicationRequest requestDTO) {
        CreditApplication application;

        if (requestDTO.getId() != null) {
            application = creditApplicationRepository.findById(requestDTO.getId())
                    .orElseThrow(() -> new NotFoundException(
                            "Pengajuan kredit dengan ID " + requestDTO.getId() + " tidak ditemukan"));
        } else {
            application = new CreditApplication();
        }

        Customer customer = customerRepository.findById(requestDTO.getCustomerId())
                .orElseThrow(() -> new NotFoundException(
                        "Customer dengan ID " + requestDTO.getCustomerId() + " tidak valid"));

        Vehicle vehicle = vehicleRepository.findById(requestDTO.getVehicleId())
                .orElseThrow(
                        () -> new NotFoundException("Vehicle dengan ID " + requestDTO.getVehicleId() + " tidak valid"));

        application.setCustomer(customer);
        application.setVehicle(vehicle);
        application.setLoanAmount(requestDTO.getLoanAmount());
        application.setTenorMonth(requestDTO.getTenorMonth());
        application.setStatus("SUBMITTED");

        CreditApplication savedApplication = creditApplicationRepository.save(application);
        return convertToResponseDTO(savedApplication);
    }

    @Override
    public void deleteApplicationById(Long id) {
        if (!creditApplicationRepository.existsById(id)) {
            throw new NotFoundException("Pengajuan kredit dengan ID " + id + " tidak ditemukan");
        }
        creditApplicationRepository.deleteById(id);
    }

    @Override
    public CreditApplicationSummaryResponse getApplicationSummaryById(Long id) {
        return creditApplicationRepository.findById(id)
                .map(this::convertToSummaryResponse)
                .orElseThrow(() -> new NotFoundException("Pengajuan kredit dengan ID " + id + " tidak ditemukan"));
    }

    private CreditApplicationSummaryResponse convertToSummaryResponse(CreditApplication app) {
        String vehicleName = app.getVehicle().getBrand() + " " + app.getVehicle().getModel();

        return new CreditApplicationSummaryResponse(
                app.getId(),
                app.getStatus(),
                app.getCustomer().getFullName(),
                app.getCustomer().getPhoneNumber(),
                vehicleName,
                app.getVehicle().getPlateNumber(),
                app.getLoanAmount(),
                app.getTenorMonth());
    }

    private CreditApplicationResponse convertToResponseDTO(CreditApplication app) {
        return new CreditApplicationResponse(
                app.getId(),
                app.getCustomer().getId(),
                app.getCustomer().getFullName(),
                app.getVehicle().getId(),
                app.getVehicle().getModel(),
                app.getLoanAmount(),
                app.getTenorMonth(),
                app.getStatus(),
                LocalDateTime.now());
    }
}