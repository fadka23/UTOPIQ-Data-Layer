package com.example.data_layer.rest;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.data_layer.DTO.Request.CreditApplicationRequest;
import com.example.data_layer.DTO.Response.CreditApplicationDashboardResponse;
import com.example.data_layer.DTO.Response.CreditApplicationResponse;
import com.example.data_layer.DTO.Response.CreditApplicationSummaryResponse;
import com.example.data_layer.Service.CreditApplicationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/credit-applications")
public class CreditApplicationController {

    private final CreditApplicationService creditApplicationService;

    public CreditApplicationController(CreditApplicationService creditApplicationService) {
        this.creditApplicationService = creditApplicationService;
    }

    @GetMapping
    public ResponseEntity<List<CreditApplicationResponse>> getAll(
            @RequestParam(required = false) String status) {

        List<CreditApplicationResponse> response = creditApplicationService.getAllApplications(status);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreditApplicationResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(creditApplicationService.getApplicationById(id));
    }

    @PostMapping
    public ResponseEntity<CreditApplicationResponse> create(
            @Valid @RequestBody CreditApplicationRequest requestDTO) {
        return new ResponseEntity<>(creditApplicationService.saveApplication(requestDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CreditApplicationResponse> update(@PathVariable Long id,
            @Valid @RequestBody CreditApplicationRequest requestDTO) {
        requestDTO.setId(id);
        return ResponseEntity.ok(creditApplicationService.saveApplication(requestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        creditApplicationService.deleteApplicationById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/summary")
    public ResponseEntity<CreditApplicationSummaryResponse> getSummaryById(@PathVariable Long id) {
        CreditApplicationSummaryResponse summary = creditApplicationService.getApplicationSummaryById(id);
        return ResponseEntity.ok(summary);
    }

    @GetMapping("/dashboard")
    public CreditApplicationDashboardResponse getDashboard(@RequestParam(required = false) Long branchId) {
        return creditApplicationService.getDashboard(branchId);
    }
}