package com.lojaveloz.servicopedidos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
@RequestMapping("/pedidos")
public class ServicoPedidosApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServicoPedidosApplication.class, args);
    }

    @GetMapping
    public String listarPedidos() {
        return "Serviço de Pedidos da Loja Veloz está rodando (Java/Spring Boot)!";
    }
}