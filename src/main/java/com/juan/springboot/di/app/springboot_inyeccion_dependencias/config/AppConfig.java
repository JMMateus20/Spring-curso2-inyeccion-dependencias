package com.juan.springboot.di.app.springboot_inyeccion_dependencias.config;

import com.juan.springboot.di.app.springboot_inyeccion_dependencias.repositories.IProductRepository;
import com.juan.springboot.di.app.springboot_inyeccion_dependencias.repositories.ProductRepository;
import com.juan.springboot.di.app.springboot_inyeccion_dependencias.repositories.ProductRepositoryJson;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

@Configuration
public class AppConfig {

    @Value("classpath:json/product.json")
    private Resource resource;

    /*
    Esta es otra forma de crear componentes de spring, sin necesidad de crear una clase aparte que sea @Repository o @Service, sino
    a traves de un metodo anotado con @Bean que retorna la instancia del componente requerido.
     */
    @Bean("Implementacion3")  //tambien le podemos colocar un identificador
    IProductRepository productRepositoryJson() {
        return new ProductRepositoryJson();
    }

    @Bean("Implementacion4")
    IProductRepository productRepositoryJson2() {
        return new ProductRepositoryJson(resource);
    }
}
