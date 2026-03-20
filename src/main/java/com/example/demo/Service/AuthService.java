package com.example.demo.Service;

import com.example.demo.Model.Usuario;
import com.example.demo.Repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private EmailService emailService;

    private Map<String, String> codigos = new HashMap<>();
    private Map<String, Long> expiracion = new HashMap<>();

    public String registrar(Usuario u) {
        if (usuarioRepo.findByCorreo(u.getCorreo()) != null) {
            return "El usuario ya existe";
        }

        usuarioRepo.save(u);
        return "OK";
    }

    public String login(String correo, String password) {
        Usuario u = usuarioRepo.findByCorreo(correo);

        if (u != null && u.getPassword().equals(password)) {
            return "OK";
        }

        return "ERROR";
    }

    public String solicitarCodigo(String correo) {
        Usuario u = usuarioRepo.findByCorreo(correo);

        if (u == null) {
            return "Usuario no encontrado";
        }

        String codigo = String.valueOf((int) (Math.random() * 900000) + 100000);

        codigos.put(correo, codigo);
        expiracion.put(correo, System.currentTimeMillis() + 300000); // 5 min

        emailService.enviarCodigo(correo, codigo);

        System.out.println("Código enviado a " + correo + ": " + codigo);

        return "Código enviado al correo";
    }

    public String verificarCodigo(String correo, String codigo, String accion, String nuevoValor, String plataforma) {

        String codigoGuardado = codigos.get(correo);
        Long tiempoExp = expiracion.get(correo);

        if (codigoGuardado == null) {
            return "No hay código generado";
        }

        if (System.currentTimeMillis() > tiempoExp) {
            codigos.remove(correo);
            expiracion.remove(correo);
            return "Código expirado";
        }

        if (!codigoGuardado.equals(codigo)) {
            return "Código incorrecto";
        }

        Usuario u = usuarioRepo.findByCorreo(correo);

        if (u == null) {
            return "Usuario no encontrado";
        }

        if (accion.equals("CAMBIO_PASSWORD")) {
            u.setPassword(nuevoValor);
            usuarioRepo.save(u);
        }

        codigos.remove(correo);
        expiracion.remove(correo);

        return "Operación realizada correctamente";
    }
}