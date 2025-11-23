package com.juan.springboot.di.app.springboot_inyeccion_dependencias.repositories;

import com.juan.springboot.di.app.springboot_inyeccion_dependencias.models.Product;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.web.context.annotation.RequestScope;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@RequestScope   //ESTADO por peticion, la coleccion cambia solo por solicitud y luego vuelve a su estado inicial
@Repository("Implementacion2")
public class ProductRepository implements IProductRepository{

    private List<Product> data;

    public ProductRepository() {
        this.data = Arrays.asList(
                new Product(1L, "Memoria Corsair 32", 300L),
                new Product(2L, "Cpu Intel Core I9", 850L),
                new Product(3L, "Teclado Razer Mini 60%", 180L),
                new Product(4L, "Motherboard Gigabyte", 490L)
        );
    }

    @Override
    public List<Product> findAll() {
        return this.data;
    }

    @Override
    public Optional<Product> findById(Long id) {
        return this.data.stream().filter(p -> p.getId().equals(id)).findFirst();
    }
}
