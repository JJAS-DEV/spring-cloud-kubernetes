package com.cursos.msvc_cursos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cursos.msvc_cursos.entity.Curso;

@Repository 
public interface CursoRepository  extends JpaRepository<Curso, Long> {
    @Modifying //se debe hacer dcuando se hace un update o delete

    @Query("delete from CursoUsuario cu where cu.UsuarioId = ?1")
    void eliminarCursoUsuarioPorId(Long id);

    
    

}

