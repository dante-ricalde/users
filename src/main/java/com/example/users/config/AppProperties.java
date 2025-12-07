package com.example.users.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "app")
public class AppProperties {

    private Security security = new Security();
    private Validation validation = new Validation();

    public Security getSecurity() { return security; }
    public Validation getValidation() { return validation; }

    public static class Security {
        private String jwtSecret;
        private String jwtIssuer;

        public String getJwtSecret() { return jwtSecret; }
        public void setJwtSecret(String jwtSecret) { this.jwtSecret = jwtSecret; }
        public String getJwtIssuer() { return jwtIssuer; }
        public void setJwtIssuer(String jwtIssuer) { this.jwtIssuer = jwtIssuer; }
    }

    public static class Validation {
        private String emailRegex;
        private String passwordRegex;

        public String getEmailRegex() { return emailRegex; }
        public void setEmailRegex(String emailRegex) { this.emailRegex = emailRegex; }
        public String getPasswordRegex() { return passwordRegex; }
        public void setPasswordRegex(String passwordRegex) { this.passwordRegex = passwordRegex; }
    }
}
