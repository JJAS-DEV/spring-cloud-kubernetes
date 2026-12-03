package com.cursos.msvc_cursos.sevices;

import java.lang.foreign.Linker.Option;
import java.util.List;
import java.util.Optional;

import com.cursos.msvc_cursos.entity.Curso;
import com.cursos.msvc_cursos.models.Usuario;

public interface CursoService {
    List<Curso> listar();

    Optional<Curso> porId(Long id);

    Curso guardar(Curso curso);

    void eliminar(Long id);
    void eliminarCursoUsuarioPorId(Long id);

    Optional<Curso> porIdwithUsuarios(Long id);

    Optional<Usuario> asignarUsuario(Usuario Usuario, Long idCurso);

    Optional<Usuario> crearUsuario(Usuario usuario, Long cursoId);

    Optional<Usuario> eliminarUsurio(Usuario usuario, Long cursoId);

}
