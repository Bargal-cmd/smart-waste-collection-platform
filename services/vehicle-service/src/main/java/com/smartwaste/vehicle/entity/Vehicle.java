/**
 * 
 */
package com.smartwaste.vehicle.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 
 */
@Entity
@Table(name = "vehicle")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle {
	public enum VehicleStatus{
		ACTIVE,
		INACTIVE,
	    MAINTENANCE,
	    AVAILABLE,
	    ON_ROUTE
		
	}
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)

	private UUID id;
	private String vehicleNumber ;
	private String vehicleType;
	@Enumerated(EnumType.STRING)
	private VehicleStatus status;
	
	private UUID driverId;
	@JsonIgnore
	private LocalDateTime createdAt;
	@JsonIgnore
	private LocalDateTime updatedAt;
	@PrePersist
	public void prePersist() {
		createdAt =LocalDateTime.now();
		updatedAt =LocalDateTime.now();
		
	}
	@PreUpdate
	public void preUpdate() {
		updatedAt = LocalDateTime.now();
	}
}
