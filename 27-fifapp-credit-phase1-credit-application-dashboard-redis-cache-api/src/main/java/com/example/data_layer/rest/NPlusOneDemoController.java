package com.example.data_layer.rest;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.data_layer.DTO.Response.CreditApplicationResponse;
import com.example.data_layer.Service.CreditApplicationService;

@RestController
@RequestMapping("/api/demo")
public class NPlusOneDemoController {
    private final CreditApplicationService creditApplicationService;

    public NPlusOneDemoController(CreditApplicationService creditApplicationService){
        this.creditApplicationService = creditApplicationService;
    }

    @GetMapping("/n-plus-one/credit-applications")
    public List<CreditApplicationResponse> getCreditApplicationsForNPlusOneDemo(){
        return creditApplicationService.getAllApplications(null);
    }
}