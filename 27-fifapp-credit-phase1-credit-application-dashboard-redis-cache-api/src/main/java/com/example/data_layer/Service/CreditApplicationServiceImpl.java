package com.example.data_layer.Service;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.data_layer.DTO.Request.CreditApplicationRequest;
import com.example.data_layer.DTO.Response.CreditApplicationDashboardResponse;
import com.example.data_layer.DTO.Response.CreditApplicationResponse;
import com.example.data_layer.DTO.Response.CreditApplicationSummaryResponse;
import com.example.data_layer.DTO.Response.DashboardGroupResponse;
import com.example.data_layer.Entity.CreditApplication;
import com.example.data_layer.Entity.Customer;
import com.example.data_layer.Entity.Vehicle;
import com.example.data_layer.common.NotFoundException;
import com.example.data_layer.dao.CreditApplicationRepository;
import com.example.data_layer.dao.CustomerRepository;
import com.example.data_layer.dao.VehicleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.Duration;

@Service
@Transactional(readOnly = true)
public class CreditApplicationServiceImpl implements CreditApplicationService {

    private final CreditApplicationRepository creditApplicationRepository;
    private final DashboardCacheService dashboardCacheService;
    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;
    private static final Long DEFAULT_BRANCH_ID = 1L;
    private static final Logger log = LoggerFactory.getLogger(CreditApplicationServiceImpl.class);

    public CreditApplicationServiceImpl(CreditApplicationRepository creditApplicationRepository,
            DashboardCacheService dashboardCacheService, CustomerRepository customerRepository,
            VehicleRepository vehicleRepository) {
        this.creditApplicationRepository = creditApplicationRepository;
        this.dashboardCacheService = dashboardCacheService;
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
        application.setBranchId(getBranchIdOrDefault(DEFAULT_BRANCH_ID));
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
                app.getBranchId(),
                app.getLoanAmount(),
                app.getTenorMonth(),
                app.getStatus(),
                LocalDateTime.now());
    }

    @Override
    public CreditApplicationDashboardResponse getDashboard(Long branchId) {
        long startTime = System.nanoTime();

        CreditApplicationDashboardResponse cachedDashboard = dashboardCacheService.get(branchId);

        if (cachedDashboard != null) {
            log.info("[DASHBOARD SERVICE] branchId={} source=redis elapsedMs={}",
                    branchId,
                    elapsedMs(startTime));
            return cachedDashboard;
        }

        CreditApplicationDashboardResponse dashboard = loadDashboardFromDatabase(branchId);
        dashboardCacheService.put(branchId, dashboard);
        log.info("[DASHBOARD SERVICE] branchId={} source=database elapsedMs={}",
                branchId,
                elapsedMs(startTime));

        return dashboard;
    }

    private CreditApplicationDashboardResponse loadDashboardFromDatabase(Long branchId) {
        long startTime = System.nanoTime();
        Object[] summary = unwrapSingleRow(creditApplicationRepository.calculateDashboardSummary(branchId));

        CreditApplicationDashboardResponse dashboard = new CreditApplicationDashboardResponse(
                branchId,
                toLong(summary[0]),
                toBigDecimal(summary[1]),
                toBigDecimal(summary[2]),
                toBigDecimal(summary[3]),
                toBigDecimal(summary[4]),
                toDashboardGroups(creditApplicationRepository.calculateDashboardByStatus(branchId)),
                toDashboardGroups(creditApplicationRepository.calculateDashboardByTenorMonth(branchId)),
                toDashboardGroups(creditApplicationRepository.calculateDashboardByVehicleBrand(branchId))
        );

        log.info("[DATABASE QUERY] dashboard aggregation branchId={} queryCount=4 elapsedMs={}",
                branchId,
                elapsedMs(startTime));
        return dashboard;
    }

    private Long getBranchIdOrDefault(Long branchId) {
        if (branchId == null) {
            return DEFAULT_BRANCH_ID;
        }

        return branchId;
    }

    private List<DashboardGroupResponse> toDashboardGroups(List<Object[]> rows) {
        return rows.stream()
                .map(row -> new DashboardGroupResponse(
                        String.valueOf(row[0]),
                        toLong(row[1]),
                        toBigDecimal(row[2])
                ))
                .toList();
    }

    private Object[] unwrapSingleRow(Object result) {
        if (result instanceof Object[] row && row.length == 1 && row[0] instanceof Object[] nestedRow) {
            return nestedRow;
        }

        return (Object[]) result;
    }

    private Long toLong(Object value) {
        if (value instanceof BigInteger bigInteger) {
            return bigInteger.longValue();
        }

        if (value instanceof Number number) {
            return number.longValue();
        }

        return Long.valueOf(String.valueOf(value));
    }

    private BigDecimal toBigDecimal(Object value) {
        if (value instanceof BigDecimal bigDecimal) {
            return bigDecimal;
        }

        if (value instanceof BigInteger bigInteger) {
            return new BigDecimal(bigInteger);
        }

        if (value instanceof Number number) {
            return BigDecimal.valueOf(number.doubleValue());
        }

        return new BigDecimal(String.valueOf(value));
    }

    private long elapsedMs(long startTime) {
        return Duration.ofNanos(System.nanoTime() - startTime).toMillis();
    }
}