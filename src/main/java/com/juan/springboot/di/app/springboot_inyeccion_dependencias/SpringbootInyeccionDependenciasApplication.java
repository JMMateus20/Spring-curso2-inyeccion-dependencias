package com.juan.springboot.di.app.springboot_inyeccion_dependencias;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;

@SpringBootApplication
@PropertySources({
        @PropertySource(value = "classpath:config.properties", encoding = "UTF-8")  //para leer el nuevo archivo properties creado
})
public class SpringbootInyeccionDependenciasApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootInyeccionDependenciasApplication.class, args);
	}

}
