package com.myCompany.device_service.repository;

import com.myCompany.device_service.entity.Parameter;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ParameterRepository extends JpaRepository<Parameter, String> {
}

