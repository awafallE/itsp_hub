package com.itsp.itsp_hub.service;

import com.itsp.itsp_hub.client.IssuerClient;
import com.itsp.itsp_hub.dto.ItspEligibilityRequest;
import com.itsp.itsp_hub.dto.ItspEligibilityResponse;
import com.itsp.itsp_hub.dto.ItspProvisioningRequest;
import com.itsp.itsp_hub.dto.ItspProvisioningResponse;
import org.springframework.stereotype.Service;

@Service
public class ItspService {

    private final IssuerClient issuerClient;

    public ItspService(IssuerClient issuerClient) {
        this.issuerClient = issuerClient;
    }

    public ItspEligibilityResponse checkEligibility(
            ItspEligibilityRequest request) {
        return issuerClient.checkEligibility(request);

    }

    public ItspProvisioningResponse approveProvisioning(
            ItspProvisioningRequest request) {
        return issuerClient.approveProvisioning(request);
    }
}
