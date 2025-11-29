package com.example.Vehicle.Insurance.Premium.dto;

import com.example.Vehicle.Insurance.Premium.enums.Vehicle;

public class PolicyOutputDto
{
    private Long id;
    private Vehicle vehicleType;
    private Integer ageOfVehicle;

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

    private Double basePremium;
    private Double finalPremium;
}
