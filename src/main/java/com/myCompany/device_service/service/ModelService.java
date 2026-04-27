package com.myCompany.device_service.service;


import com.myCompany.device_service.entity.Model;
import com.myCompany.device_service.repository.ModelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ModelService {

    private final ModelRepository modelRepository;

    public Model save(Model model) {
        return modelRepository.save(model);
    }

    public List<Model> getAll() {
        return modelRepository.findAll();
    }
}
