package com.example.Vehicle.Insurance.Premium.service;

import com.example.Vehicle.Insurance.Premium.dto.PolicyInputDto;
import com.example.Vehicle.Insurance.Premium.dto.PolicyOutputDto;
import com.example.Vehicle.Insurance.Premium.entity.Policy;
import com.example.Vehicle.Insurance.Premium.enums.Vehicle;
import com.example.Vehicle.Insurance.Premium.repository.PolicyRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PolicyService
{
    @Autowired
    private PolicyRepo policyRepo;

    public String addPolicy(PolicyInputDto policyInputDto)
    {
        Policy policy = new Policy();
        policy.setVehicleType(policyInputDto.getVehicleType());
        policy.setAgeOfVehicle(policyInputDto.getAgeOfVehicle());
        policy.setBasePremium(policyInputDto.getBasePremium());
        double finalPremium= getPremium(policyInputDto);
        policy.setFinalPremium(finalPremium);

        policyRepo.save(policy);
        return "Policy Added Successfully!!!";
    }

    public PolicyOutputDto getPolicyById(Long id)
    {
        Policy policy= policyRepo.findById(id).orElse(null);
        PolicyOutputDto policyOutputDto = new PolicyOutputDto();
        policyOutputDto.setAgeOfVehicle(policy.getAgeOfVehicle());
        policyOutputDto.setBasePremium(policy.getBasePremium());
        policyOutputDto.setVehicleType(policy.getVehicleType());
        policyOutputDto.setFinalPremium(policy.getFinalPremium());
        policyOutputDto.setId(policy.getId());

        return policyOutputDto;
    }

    public double getPremium(PolicyInputDto policyInputDto)
    {
        double basePremium= policyInputDto.getBasePremium();
        double finalPremium=basePremium;

        if(policyInputDto.getAgeOfVehicle()>10)
        {
            finalPremium+=1000;
        }
        if(policyInputDto.getBasePremium()>20000)
        {
            finalPremium+=finalPremium*0.05;
        }
        if(policyInputDto.getVehicleType()== Vehicle.CAR)
        {
            finalPremium+=finalPremium*0.12;
        }
        if(policyInputDto.getVehicleType()== Vehicle.BIKE)
        {
            finalPremium+=finalPremium*0.08;
        }
        if(policyInputDto.getVehicleType()== Vehicle.TRUCK)
        {
            finalPremium+=finalPremium*0.18;
        }

        return finalPremium;

    }

}
