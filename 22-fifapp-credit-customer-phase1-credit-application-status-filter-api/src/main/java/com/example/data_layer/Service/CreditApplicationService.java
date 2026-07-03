package com.example.data_layer.Service;

import java.util.List;

import com.example.data_layer.DTO.Request.CreditApplicationRequest;
import com.example.data_layer.DTO.Response.CreditApplicationResponse;

public interface CreditApplicationService {
    List<CreditApplicationResponse> getAllApplications(String status);
    CreditApplicationResponse getApplicationById(Long id);
    CreditApplicationResponse saveApplication(CreditApplicationRequest requestDTO);
    void deleteApplicationById(Long id);
}