package com.myCompany.device_service.controller;

import com.myCompany.device_service.entity.Parameter;
import com.myCompany.device_service.service.ParameterService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RequestMapping("/parameters")
@RequiredArgsConstructor
public class ParameterController {

    private final ParameterService parameterService;

    @PostMapping
    public Parameter create(@RequestBody Parameter parameter){
        return parameterService.save(parameter);
    }

    @GetMapping
    public List<Parameter> getAll(){
        return parameterService.getAll();
    }

}


