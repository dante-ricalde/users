package com.example.users.api.dto;

import jakarta.validation.constraints.NotBlank;

public class PhoneDTO {
    @NotBlank
    private String number;
    @NotBlank
    private String citycode;
    @NotBlank
    private String contrycode;

    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }
    public String getCitycode() { return citycode; }
    public void setCitycode(String citycode) { this.citycode = citycode; }
    public String getContrycode() { return contrycode; }
    public void setContrycode(String contrycode) { this.contrycode = contrycode; }
}
