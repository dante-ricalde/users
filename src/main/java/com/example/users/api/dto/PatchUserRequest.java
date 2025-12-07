package com.example.users.api.dto;

import jakarta.validation.Valid;
import java.util.List;

public class PatchUserRequest {
    private String name;
    private String password; // validación en el servicio si viene presente
    @Valid
    private List<PhoneDTO> phones;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public List<PhoneDTO> getPhones() { return phones; }
    public void setPhones(List<PhoneDTO> phones) { this.phones = phones; }
}
