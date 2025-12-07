package com.example.users.api.dto;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;
import com.fasterxml.jackson.annotation.JsonProperty;

public class UserResponse {
    private UUID id;
    private String name;
    private String email;
    private List<PhoneDTO> phones;
    private OffsetDateTime created;
    private OffsetDateTime modified;
    private OffsetDateTime lastLogin;
    private String token;
    @JsonProperty("isactive")
    private boolean isactive;

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<PhoneDTO> getPhones() { return phones; }
    public void setPhones(List<PhoneDTO> phones) { this.phones = phones; }
    public OffsetDateTime getCreated() { return created; }
    public void setCreated(OffsetDateTime created) { this.created = created; }
    public OffsetDateTime getModified() { return modified; }
    public void setModified(OffsetDateTime modified) { this.modified = modified; }
    public OffsetDateTime getLastLogin() { return lastLogin; }
    public void setLastLogin(OffsetDateTime lastLogin) { this.lastLogin = lastLogin; }
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    @JsonProperty("isactive")
    public boolean isIsactive() { return isactive; }
    @JsonProperty("isactive")
    public void setIsactive(boolean isactive) { this.isactive = isactive; }
}
