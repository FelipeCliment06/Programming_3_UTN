package com.example.securitydemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HolaController {

    @GetMapping("/publico")
    public String publico() {
        return "Cualquiera puede ver esto";
    }

    @GetMapping("/user")
    public String soloUser() {
        return "Solo usuarios con rol USER pueden ver esto";
    }

    @GetMapping("/admin")
    public String soloAdmin() {
        return "Solo ADMIN puede ver esto";
    }
}