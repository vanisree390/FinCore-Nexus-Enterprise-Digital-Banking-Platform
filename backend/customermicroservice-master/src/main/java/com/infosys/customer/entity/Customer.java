package com.infosys.customer.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private UUID customerId;
    private String name;

    @Enumerated(EnumType.STRING)
    private KycStatus kycStatus;

    public Customer(){
    }
    public Customer(UUID customerId, String name, KycStatus kycStatus){
        this.customerId= customerId;
        this.name=name;
        this.kycStatus=kycStatus;
    }

    public UUID getCustomerId() {
        return customerId;
    }
    public void setCustomerId(UUID customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public KycStatus getKycStatus() {
        return kycStatus;
    }

    public void setKycStatus(KycStatus kycStatus) {
        this.kycStatus = kycStatus;
    }
}
