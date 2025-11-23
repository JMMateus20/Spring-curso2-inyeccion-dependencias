package com.juan.springboot.di.app.springboot_inyeccion_dependencias.controllers;

import com.juan.springboot.di.app.springboot_inyeccion_dependencias.models.Product;
import com.juan.springboot.di.app.springboot_inyeccion_dependencias.services.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SomeController {

    private final IProductService service;

    @Autowired
    public SomeController(IProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<Product> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Product show(@PathVariable Long id) throws Exception {
        return service.findById(id);
    }
}
