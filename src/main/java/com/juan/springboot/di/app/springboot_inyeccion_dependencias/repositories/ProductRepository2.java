package com.juan.springboot.di.app.springboot_inyeccion_dependencias.repositories;

import com.juan.springboot.di.app.springboot_inyeccion_dependencias.models.Product;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Primary
@Repository("Implementacion1")
public class ProductRepository2 implements IProductRepository{
    @Override
    public List<Product> findAll() {
        return List.of(new Product(1L, "Producto de prueba", 100L));
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.of(new Product(1L, "Producto de prueba", 100L));
    }
}
