package com.myCompany.device_service.repository;

import com.myCompany.device_service.entity.Model;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ModelRepository extends JpaRepository<Model, String> {
}

