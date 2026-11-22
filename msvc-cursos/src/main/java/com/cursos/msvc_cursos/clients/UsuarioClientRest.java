package com.cursos.msvc_cursos.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.cursos.msvc_cursos.models.Usuario;

@FeignClient (name = "msvc-usuarios",url = "http://localhost:8001")
public interface UsuarioClientRest {
    @GetMapping ("/{id}")
    public Usuario getUsuarioById(@PathVariable Long id);
    @PostMapping ("/")
    Usuario crear(@RequestBody  Usuario usuario);
}
