package com.workflow.workflow_engine.model;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

/*
 * BaseEntity is used as a parent class
 * so all tables inherit common fields.
 */
@Getter
@Setter
@MappedSuperclass
public abstract class BaseEntity {

    /*
     * Primary key for all entities
     */
    @Id
    @GeneratedValue
    private UUID id;

    /*
     * Timestamp when record is created
     */
    private LocalDateTime createdAt;

    /*
     * Timestamp when record is updated
     */
    private LocalDateTime updatedAt;

    /*
     * Automatically set timestamps
     */
    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}