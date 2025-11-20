package com.supnum.server_management.model;

import jakarta.persistence.*;

@Entity
@Table(name = "servers")
public class Server {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(name = "ip_address", nullable = false, unique = true)
    private String ipAddress;
    
    @Column(nullable = false)
    private Boolean status = false;

    // Constructeur par défaut
    public Server() {
    }

    // Constructeur avec paramètres
    public Server(String name, String ipAddress) {
        this.name = name;
        this.ipAddress = ipAddress;
        this.status = false;
    }

    // GETTERS
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public Boolean getStatus() {
        return status;
    }

    // SETTERS
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }
}