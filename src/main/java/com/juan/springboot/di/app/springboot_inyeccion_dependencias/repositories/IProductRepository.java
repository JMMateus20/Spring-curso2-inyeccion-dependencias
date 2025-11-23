package com.juan.springboot.di.app.springboot_inyeccion_dependencias.repositories;

import com.juan.springboot.di.app.springboot_inyeccion_dependencias.models.Product;

import java.util.List;
import java.util.Optional;

public interface IProductRepository {

    /*
    En spring boot, la inyeccion de dependencias se hace con @Autowired y usando siempre la interfaz, ya que spring solo va a buscar la
    implementacion. Pero que pasa si una interfaz tiene mas de una implementacion, es decir, dos clases que implementen esa misma interfaz,
    debemos indicarle a spring, al inyectar el componente, cual de las dos implementaciones debe usar.

     Por ejemplo, este repositorio tiene dos implementaciones: ProductRepository y
     ProductRepository2, para indicar cual usar hay dos formas, usando la anotacion
     @Primary sobre la implementacion deseada.
     */

    List<Product> findAll();

    Optional<Product> findById(Long id);


}
