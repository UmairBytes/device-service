package com.myCompany.device_service.controller;

import com.myCompany.device_service.entity.Model;
import com.myCompany.device_service.service.ModelService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/models")
@RequiredArgsConstructor
public class ModelController {

    private final ModelService modelService;

    @PostMapping
    public Model create(@RequestBody Model model){
        return modelService.save(model);
    }

    @GetMapping
    public List<Model> getAll(){
        return modelService.getAll();
    }
}

