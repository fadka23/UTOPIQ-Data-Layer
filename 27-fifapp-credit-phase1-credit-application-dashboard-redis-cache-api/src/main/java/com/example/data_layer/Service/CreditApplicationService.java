package com.example.data_layer.Service;

import java.util.List;

import com.example.data_layer.DTO.Request.CreditApplicationRequest;
import com.example.data_layer.DTO.Response.CreditApplicationDashboardResponse;
import com.example.data_layer.DTO.Response.CreditApplicationResponse;
import com.example.data_layer.DTO.Response.CreditApplicationSummaryResponse;

public interface CreditApplicationService {
    List<CreditApplicationResponse> getAllApplications(String status);

    CreditApplicationResponse getApplicationById(Long id);

    CreditApplicationSummaryResponse getApplicationSummaryById(Long id);

    CreditApplicationResponse saveApplication(CreditApplicationRequest requestDTO);

    void deleteApplicationById(Long id);

    CreditApplicationDashboardResponse getDashboard(Long branchId);
}