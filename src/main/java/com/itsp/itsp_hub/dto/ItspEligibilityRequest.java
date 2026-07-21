package com.itsp.itsp_hub.dto;

import jakarta.validation.constraints.NotBlank;

public class ItspEligibilityRequest {

    @NotBlank(message = "pan is required")
    private String pan;

    @NotBlank(message = "scheme is required")
    private String scheme; // VISA, MASTERCARD

    @NotBlank(message = "panReferenceId is required")
    private String panReferenceId;

    private String tokenRequestorId; //null for in-app flow

    private String walletType;

    private String lifeCycleTraceId;

    public String getPan() {
        return pan;
    }

    public void setPan(String pan) {
        this.pan = pan;
    }

    public String getScheme() {
        return scheme;
    }

    public void setScheme(String scheme) {
        this.scheme = scheme;
    }

    public String getPanReferenceId() {
        return panReferenceId;
    }

    public void setPanReferenceId(String panReferenceId) {
        this.panReferenceId = panReferenceId;
    }

    public String getTokenRequestorId() {
        return tokenRequestorId;
    }

    public void setTokenRequestorId(String tokenRequestorId) {
        this.tokenRequestorId = tokenRequestorId;
    }

    public String getWalletType() {
        return walletType;
    }

    public void setWalletType(String walletType) {
        this.walletType = walletType;
    }

    public String getLifeCycleTraceId() {
        return lifeCycleTraceId;
    }

    public void setLifeCycleTraceId(String lifeCycleTraceId) {
        this.lifeCycleTraceId = lifeCycleTraceId;
    }
}
