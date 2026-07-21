package com.itsp.itsp_hub.controller;

import com.itsp.itsp_hub.dto.ItspEligibilityRequest;
import com.itsp.itsp_hub.dto.ItspEligibilityResponse;
import com.itsp.itsp_hub.dto.ItspProvisioningRequest;
import com.itsp.itsp_hub.dto.ItspProvisioningResponse;
import com.itsp.itsp_hub.service.ItspService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ItspController {
    private final ItspService itspService;
    public ItspController(ItspService itspService) {
        this.itspService = itspService;
    }


    @PostMapping("/api/itsp/eligibility")
    public ResponseEntity<ItspEligibilityResponse> checkEligibility(
            @Valid @RequestBody ItspEligibilityRequest request) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(itspService.checkEligibility(request));
    }


    @PostMapping("/api/itsp/provisioning/approve")
    public ResponseEntity<ItspProvisioningResponse> approveProvisioning(
            @Valid @RequestBody ItspProvisioningRequest request) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(itspService.approveProvisioning(request));
    }

}


