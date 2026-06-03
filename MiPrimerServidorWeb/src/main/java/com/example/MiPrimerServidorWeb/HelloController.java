package com.example.MiPrimerServidorWeb;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class HelloController {
    @GetMapping("/hello")
    public String hello(){
        return "Hola desde mi controlador Spring";

    }

    @GetMapping("/saludo")
    public String saludar(@RequestParam String nombre){
        return "Hola " + nombre + " este es mi servidor de aplicaciones";

    }

    @PostMapping("/mensaje")
    public String recibirMensaje(@RequestBody String mensaje){

        return "recibir tu mensaje " + mensaje;
    }
}
