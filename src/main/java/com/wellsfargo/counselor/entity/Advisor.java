package com.wellsfargo.counselor.entity;


import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Advisor {

    @Id
    @GeneratedValue()
    private long advisorId;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private String email;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String lastActionBy;
    private boolean active;

    protected Advisor() {

    }

    public Advisor(String firstName, String lastName, String address, String phone, String email,
		    		LocalDateTime createdAt, LocalDateTime updatedAt,
		            String lastActionBy, boolean active) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.lastActionBy = lastActionBy;
        this.active = active;
    }

    public Long getAdvisorId() {
        return advisorId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    public LocalDateTime getCreatedAt() { 
    	return createdAt; 
    }
    
    public void setCreatedAt(LocalDateTime createdAt) { 
    	this.createdAt = createdAt; 
    }
    
    public LocalDateTime getUpdatedAt() { 
    	return updatedAt; 
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) { 
    	this.updatedAt = updatedAt; 
    }
    
    public String getLastActionBy() { 
    	return lastActionBy; 
    }
    
    public void setLastActionBy(String lastActionBy) { 
    	this.lastActionBy = lastActionBy; 
    }
    
    public boolean isActive() { 
    	return active; 
    }
    
    public void setActive(boolean active) { 
    	this.active = active; 
    }
}
