package com.example.Vehicle.Insurance.Premium.controller;

import com.example.Vehicle.Insurance.Premium.dto.PolicyInputDto;
import com.example.Vehicle.Insurance.Premium.dto.PolicyOutputDto;
import com.example.Vehicle.Insurance.Premium.service.PolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class PolicyController
{
    @Autowired
    private PolicyService policyService;

    @PostMapping("/addPolicy")
    public ResponseEntity<String> addPolicy(@RequestBody PolicyInputDto policyInputDto)
    {
        return ResponseEntity.ok(policyService.addPolicy(policyInputDto));
    }

    @GetMapping("getPolicyById")
    public ResponseEntity<PolicyOutputDto> getPolicyById(@RequestParam Long id)
    {
        return ResponseEntity.ok(policyService.getPolicyById(id));
    }
}
