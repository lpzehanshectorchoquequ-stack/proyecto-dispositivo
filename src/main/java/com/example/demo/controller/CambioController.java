package com.example.demo.controller;

import com.example.demo.service.CambioService;
import com.example.demo.service.impl.CambioServiceImpl;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CambioController {

    private CambioService cambioService = new CambioServiceImpl();

    @GetMapping("/cambio")
    public double convertir(
            @RequestParam double bolivianos,
            @RequestParam double tipoCambio) {

        return cambioService.convertir(bolivianos, tipoCambio);
    }
}