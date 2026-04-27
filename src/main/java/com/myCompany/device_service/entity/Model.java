package com.myCompany.device_service.entity;

import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@jakarta.persistence.Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Model {

    @Id
    private String id;

    private String description;

    @ManyToMany
    @JoinTable(
            name = "model_parameters",
            joinColumns = @JoinColumn(name = "model_id"),
            inverseJoinColumns = @JoinColumn(name = "parameter_id")
    )
    private List<Parameter> parameters;
}

