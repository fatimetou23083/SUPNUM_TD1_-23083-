package com.supnum.server_management.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

/**
 * Charge utile utilisée lors de la création d'une nouvelle ressource serveur.
 */
public class ServerRequest {

    @NotBlank(message = "Le nom du serveur est obligatoire")
    private String name;

    @NotBlank(message = "L'adresse IP est obligatoire")
    @Pattern(
            regexp = "^((25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.|$)){4}$",
            message = "L'adresse IP doit être au format IPv4"
    )
    private String ipAddress;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }
}

