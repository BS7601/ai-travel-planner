package com.prime.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginTable {

    @Id
    private Long loggingMasterId;
    private UUID loggingReferencId;
    private String username;
    private String password;
    private LocalDateTime createdOn;
    private String createdBy;

    public Long getLoggingMasterId() {
        return loggingMasterId;
    }

    public void setLoggingMasterId(Long loggingMasterId) {
        this.loggingMasterId = loggingMasterId;
    }

    public UUID getLoggingRerencId() {
        return loggingReferencId;
    }

    public void setLoggingRerencId(UUID loggingRerencId) {
        this.loggingReferencId = loggingRerencId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDateTime getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(LocalDateTime createdOn) {
        this.createdOn = createdOn;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }
}
