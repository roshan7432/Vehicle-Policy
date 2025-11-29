package com.example.Vehicle.Insurance.Premium.repository;

import com.example.Vehicle.Insurance.Premium.entity.Policy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PolicyRepo extends JpaRepository<Policy,Long>
{

}
