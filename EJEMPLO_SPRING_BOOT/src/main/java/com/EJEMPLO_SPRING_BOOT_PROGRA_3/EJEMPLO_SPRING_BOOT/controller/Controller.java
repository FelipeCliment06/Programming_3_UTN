package com.EJEMPLO_SPRING_BOOT_PROGRA_3.EJEMPLO_SPRING_BOOT.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/hola")
    public String hola(){return "hola";}


    @GetMapping("/saludo/{nombre}/{apellido}")
    public String saludoPersonalizado(@PathVariable String nombre, @PathVariable String apellido){
        return "hola "+ nombre + " " + apellido;
    }
}
