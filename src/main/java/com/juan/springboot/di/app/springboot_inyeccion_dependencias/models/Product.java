package com.juan.springboot.di.app.springboot_inyeccion_dependencias.models;

public class Product implements Cloneable{   //para mantener principio de inmutabilidad y permitir que una instancia de Product se pueda clonar

    private Long id;
    private String nombre;
    private Long price;

    public Product(){}

    public Product(Long id, String nombre, Long price) {
        this.id = id;
        this.nombre = nombre;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    @Override
    public Object clone() {   //metodo para clonar automaticamente una instancia de la clase actual
        try{
            return super.clone();
        }catch(CloneNotSupportedException e) {
            return new Product(this.id, this.nombre, this.price);
        }
    }
}
