package com.juan.springboot.di.app.springboot_inyeccion_dependencias.services;

import com.juan.springboot.di.app.springboot_inyeccion_dependencias.models.Product;
import com.juan.springboot.di.app.springboot_inyeccion_dependencias.repositories.IProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService implements IProductService{

    //@Qualifier("Implementacion2")
    private IProductRepository rep;

    @Value("${config.imp}")
    private Double propValueImp;

    /*
    @Autowired
    public ProductService(@Qualifier("Implementacion2") IProductRepository rep) {  //inyeccion por constructor
        this.rep = rep;
    }*/

    @Autowired  //con @Qualifier indicamosque este service utilizará ProductRepository y no el @Primary, que es ProductRepository2
    public void setRep(@Qualifier("Implementacion4") IProductRepository rep) {   //inyeccion por setter
        this.rep = rep;
    }

    @Override
    public List<Product> findAll() {
        return rep.findAll().stream().map(p -> {
            Double priceImp = p.getPrice()*propValueImp;
            //return new Product(p.getId(), p.getNombre(), priceImp.longValue());   //esto se hace para el principio de inmutabilidad no cambiar el producto original se crea una copia
            Product newProduct = (Product) p.clone();  //creamos una copia o un clon del objeto original
            newProduct.setPrice(priceImp.longValue());  //modificamos esa nueva instancia y NO la instancia original
            return newProduct;
        }).toList();                                                              //aunque el map crea una nueva lista, al utilizar el objeto Producto de la lista original, modifica la referencia original
    }

    @Override
    public Product findById(Long id) throws Exception {
        Optional<Product> productOpt = rep.findById(id);
        if (productOpt.isEmpty()) {
            throw new Exception("No encontrado!");
        }
        return productOpt.get();
    }
}
