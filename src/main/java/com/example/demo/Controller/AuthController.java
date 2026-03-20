package com.example.demo.Controller;

import com.example.demo.Model.Usuario;
import com.example.demo.Service.AuthService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService service;

    @PostMapping("/registro")
    public String registro(@RequestBody Usuario u) {
        return service.registrar(u);
    }

    @PostMapping("/login")
    public String login(@RequestBody Usuario u) {
        return service.login(u.getCorreo(), u.getPassword());
    }

    @PostMapping("/solicitar-codigo")
    public String solicitarCodigo(@RequestParam String correo) {
        return service.solicitarCodigo(correo);
    }

    @PostMapping("/verificar")
    public String verificar(
            @RequestParam String correo,
            @RequestParam String codigo,
            @RequestParam String accion,
            @RequestParam(required = false) String nuevoValor,
            @RequestHeader(value = "User-Agent", defaultValue = "WEB") String ua) {

        String plataforma = ua.contains("Mobile") ? "MOVIL" : "WEB";

        return service.verificarCodigo(correo, codigo, accion, nuevoValor, plataforma);
    }
}