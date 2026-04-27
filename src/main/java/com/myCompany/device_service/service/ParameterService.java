package com.myCompany.device_service.service;

import com.myCompany.device_service.entity.Parameter;
import com.myCompany.device_service.repository.ParameterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ParameterService {

    private final ParameterRepository parameterRepository;

    public Parameter save(Parameter parameter) {
        return parameterRepository.save(parameter);
    }

    public List<Parameter> getAll() {
        return parameterRepository.findAll();
    }
}

