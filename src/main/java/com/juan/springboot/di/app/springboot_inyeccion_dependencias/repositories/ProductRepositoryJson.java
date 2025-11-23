package com.juan.springboot.di.app.springboot_inyeccion_dependencias.repositories;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.juan.springboot.di.app.springboot_inyeccion_dependencias.models.Product;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class ProductRepositoryJson implements IProductRepository{

    private List<Product> products;

    /*
    @Value("classpath:json/product.json")
    private Resource resource;*/


    public ProductRepositoryJson() {
        /*
        La interfaz Resource accede a la carpeta resources de nuestro proyecto,
        con esta clase podemos acceder al contenido de la carpeta resources, en este caso,
        podemos acceder al archivo product.json, si esta dentro de otra carpeta, por ejemplo,
        json, colocamos json/product.json, ya que se encuentra en la raiz del directorio
        resources. Pero otra forma seríaa declarar el objeto Resource como atributo de la
        clase, asi como esta arriba, usando la anotacion @Value, PERO eso no va a funcionar
        si la clase no está anotada como un componente de spring, ya sea con @Component,
        @Configuration, @Service, @Repository, etc... Esta clase esta siendo usada a traves
        de un @Bean en la clase AppConfig anotada con @Configuration, desde esa clase SI
        se podria usar el atributo anotado con @Value, ya que si es componente de spring, ya que
        esta anotada con @Configuration, declaramos el atributo en esa clase y lo pasamos por
        constructor a esta clase a traves del metodo @Bean. Esta forma tambien esta implementada
        en el otro constructor de esta clase.

        Esa seria otra forma mas declarativa.
         */
        Resource resource = new ClassPathResource("json/product.json");
        this.setList(resource);
    }

    //segundo constructor segunda forma: pasarle el objeto Resource por constructor
    public ProductRepositoryJson(Resource resource) {
        this.setList(resource);
    }

    private void setList(Resource resource) {
        ObjectMapper om = new ObjectMapper();  //el mapper de jackson para mapear json a objetos de java
        try{
            //aca leemos el contenido del archivo y lo convertimos a un arreglo de tipo Product
            this.products = Arrays.asList(om.readValue(resource.getFile(), Product[].class));
        }catch(Exception e){
            e.printStackTrace();
        }
    }


    @Override
    public List<Product> findAll() {
        return this.products;
    }

    @Override
    public Optional<Product> findById(Long id) {
        return this.products.stream().filter(p -> p.getId().equals(id)).findFirst();
    }
}
