package com.juan.springboot.di.app.springboot_inyeccion_dependencias.services;

import com.juan.springboot.di.app.springboot_inyeccion_dependencias.models.Product;

import java.util.List;

public interface IProductService {

    List<Product> findAll();

    Product findById(Long id) throws Exception;
}
