package com.example.Vehicle.Insurance.Premium.entity;

import com.example.Vehicle.Insurance.Premium.enums.Vehicle;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Policy
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private Vehicle vehicleType;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Vehicle getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(Vehicle vehicleType) {
        this.vehicleType = vehicleType;
    }

    public Integer getAgeOfVehicle() {
        return ageOfVehicle;
    }

    public void setAgeOfVehicle(Integer ageOfVehicle) {
        this.ageOfVehicle = ageOfVehicle;
    }

    public Double getBasePremium() {
        return basePremium;
    }

    public void setBasePremium(Double basePremium) {
        this.basePremium = basePremium;
    }

    public Double getFinalPremium() {
        return finalPremium;
    }

    public void setFinalPremium(Double finalPremium) {
        this.finalPremium = finalPremium;
    }

    private Integer ageOfVehicle;
    private Double basePremium;
    private Double finalPremium;

}
