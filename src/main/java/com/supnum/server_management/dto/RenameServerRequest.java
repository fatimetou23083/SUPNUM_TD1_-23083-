package com.supnum.server_management.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Payload used to rename an existing server.
 */
public class RenameServerRequest {

    @NotBlank(message = "Le nouveau nom est obligatoire")
    private String newName;

    public String getNewName() {
        return newName;
    }

    public void setNewName(String newName) {
        this.newName = newName;
    }
}

