package com.autofix.dto;

import jakarta.validation.constraints.*;

public class CreateOrderRequest {

    @NotBlank
    private String customerName;

    @NotBlank
    @Pattern(regexp = "^\\+?[0-9]+$", message = "Only numbers")
    @Size(min = 9, max = 16, message = "phone must have 9-15 digits")
    private String phoneNumber;

    @NotBlank
    private String brand;

    @NotBlank
    private String model;

    @NotBlank
    @Pattern(regexp = "[A-HJ-NPR-Z0-9]{17}")
    private String vin;

    @NotBlank
    private String registrationNumber;

    @NotNull
    @Min(0)
    private Integer mileage;

    @NotBlank
    @Size(max = 500)
    private String faultDescription;

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getVin() {
        return vin;
    }

    public void setVin(String vin) {
        this.vin = vin;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public Integer getMileage() {
        return mileage;
    }

    public void setMileage(Integer mileage) {
        this.mileage = mileage;
    }

    public String getFaultDescription() {
        return faultDescription;
    }

    public void setFaultDescription(String faultDescription) {
        this.faultDescription = faultDescription;
    }
}
