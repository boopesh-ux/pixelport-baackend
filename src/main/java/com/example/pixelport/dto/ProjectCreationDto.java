package com.example.pixelport.dto;

import jakarta.validation.constraints.*;

public class ProjectCreationDto {

    @NotBlank(message = "Project name is required")
    private String name;

    @NotBlank(message = "Client name is required")
    private String clientName;

    @NotNull(message = "Storage limit is required")
    @Min(value = 1, message = "Storage limit must be at least 1 byte")
    private Long storageLimit;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getClientName() { return clientName; }
    public void setClientName(String clientName) { this.clientName = clientName; }

    public Long getStorageLimit() { return storageLimit; }
    public void setStorageLimit(Long storageLimit) { this.storageLimit = storageLimit; }

}
