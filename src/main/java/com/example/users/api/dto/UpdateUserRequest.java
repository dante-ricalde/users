package com.example.users.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

public class UpdateUserRequest {
    @NotBlank
    private String name;
    @NotBlank
    private String password; // se valida en servicio con regex configurable
    @Valid
    private List<PhoneDTO> phones;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public List<PhoneDTO> getPhones() { return phones; }
    public void setPhones(List<PhoneDTO> phones) { this.phones = phones; }
}
