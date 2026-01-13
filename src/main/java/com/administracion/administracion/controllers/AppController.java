package com.administracion.administracion.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/api/admin")
public class AppController {

    @GetMapping("/showUsers")
    public String getMethodName() {
        return "aqui mostrara los usuarios registrados";
    }
    
    
}