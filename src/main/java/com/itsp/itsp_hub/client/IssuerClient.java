package com.itsp.itsp_hub.client;

import com.itsp.itsp_hub.dto.ItspEligibilityRequest;
import com.itsp.itsp_hub.dto.ItspEligibilityResponse;
import com.itsp.itsp_hub.dto.ItspProvisioningRequest;
import com.itsp.itsp_hub.dto.ItspProvisioningResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class IssuerClient {

    private final RestClient restClient;

    public IssuerClient(@Value("${card-service.url}") String baseUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    public ItspEligibilityResponse checkEligibility(
            ItspEligibilityRequest request) {
        return restClient.post()
                .uri("/api/issuer/eligibility")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .body(ItspEligibilityResponse.class);
    }

    public ItspProvisioningResponse approveProvisioning(
            ItspProvisioningRequest request) {
        return restClient.post()
                .uri("/api/issuer/provisioning/approve")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .body(ItspProvisioningResponse.class);
    }
}