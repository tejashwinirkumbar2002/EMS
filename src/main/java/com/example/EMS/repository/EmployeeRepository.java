package com.example.EMS.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.EMS.entity.mvcentity;

public interface EmployeeRepository extends JpaRepository<mvcentity, Integer>{

}
