package com.wellsfargo.counselor.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "portfolios")
public class Portfolio {
	
	@Id
    @GeneratedValue
    private long portfolioId;
	
	@OneToOne
    @JoinColumn(name = "clientId", nullable = false)
    private Client client;
	
	private String name;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String lastActionBy;
    
    @OneToMany(mappedBy = "portfolio", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Security> securities;
    
 // Constructor
    public Portfolio(Client client, String name, LocalDateTime createdAt,
                     LocalDateTime updatedAt, String lastActionBy) {
        this.client = client;
        this.name = name;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.lastActionBy = lastActionBy;
    }
    
 // Getters and setters
    public long getportfolioId() { return portfolioId; }
    
    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    public String getLastActionBy() { return lastActionBy; }
    public void setLastActionBy(String lastActionBy) { this.lastActionBy = lastActionBy; }
    
 

}
