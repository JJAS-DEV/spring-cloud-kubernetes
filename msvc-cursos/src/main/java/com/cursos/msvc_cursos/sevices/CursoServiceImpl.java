package com.cursos.msvc_cursos.sevices;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.cursos.msvc_cursos.clients.UsuarioClientRest;
import com.cursos.msvc_cursos.entity.Curso;
import com.cursos.msvc_cursos.entity.CursoUsuario;
import com.cursos.msvc_cursos.models.Usuario;
import com.cursos.msvc_cursos.repository.CursoRepository;

import feign.FeignException;

@Service
public class CursoServiceImpl implements CursoService {

    @Autowired
    private CursoRepository cursoRepository;
    @Autowired
    private UsuarioClientRest clientRest;

    @Autowired


    @Override
    @Transactional(readOnly = true)
    public List<Curso> listar() {
        return cursoRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Curso> porId(Long id) {
        return cursoRepository.findById(id);
    }

    @Override
    @Transactional
    public Curso guardar(Curso curso) {
        return cursoRepository.save(curso);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        cursoRepository.deleteById(id);
    }

    @Override
    @Transactional 
    public Optional<Usuario> asignarUsuario(Usuario usuario, Long idCurso) {

        Optional<Curso> o = cursoRepository.findById(idCurso);
        if (o.isPresent()) {
            Usuario usuarioMsvc = clientRest.getUsuarioById(usuario.getId());

            Curso curso = o.get();
            CursoUsuario cursoUsuario = new CursoUsuario();
            cursoUsuario.setUsuarioId(usuarioMsvc.getId());

            curso.addCursoUsuario(cursoUsuario);

            cursoRepository.save(curso);

            return Optional.of(usuarioMsvc);

        }

        return Optional.empty();
        // TODO Auto-generated method stub
    }

    @Override
    @Transactional

    public Optional<Usuario> crearUsuario(Usuario usuario, Long cursoId) {
        Optional<Curso> o = cursoRepository.findById(cursoId);
        if (o.isPresent()) {
            Usuario usuarioMsvc = clientRest.crear(usuario);

            System.out.println("usuario creado en msvc-usuarios: " + usuarioMsvc.getId() + " " + usuarioMsvc.getNombre());

            Curso curso = o.get();
            CursoUsuario cursoUsuario = new CursoUsuario();
            cursoUsuario.setUsuarioId(usuarioMsvc.getId());

            curso.addCursoUsuario(cursoUsuario);

            cursoRepository.save(curso);

            return Optional.of(usuarioMsvc);

        }

        return Optional.empty();
        // TODO Auto-generated method stub
    }

    @Override
    @Transactional
    public Optional<Usuario> eliminarUsurio(Usuario usuario, Long cursoId) {

        Optional<Curso> o = cursoRepository.findById(cursoId);
        if (o.isPresent()) {
            Usuario usuarioMsvc = clientRest.getUsuarioById(usuario.getId());

            Curso curso = o.get();
            CursoUsuario cursoUsuario = new CursoUsuario();
            cursoUsuario.setUsuarioId(usuarioMsvc.getId());

            curso.removeCursoUsurio(cursoUsuario);

            cursoRepository.save(curso);

            return Optional.of(usuarioMsvc);

        }

        return Optional.empty();
        // TODO Auto-generated method stub
    }

    @Override
    @Transactional (readOnly = true)
    public Optional<Curso> porIdwithUsuarios(Long id) {

        Optional<Curso> o = cursoRepository.findById(id);
        if (o.isPresent()) {
            
            Curso curso = o.get();
            if (!curso.getCursoUsuarios().isEmpty()) {
                List<Long> ids = curso.getCursoUsuarios().stream().map(cu -> cu.getUsuarioId())
                .collect(Collectors.toList());
                List<Usuario> usuarios = clientRest.obtenerAlummnosPorCurso(ids);
                curso.setUsuarios(usuarios);
            }
            return Optional.of(curso);
        }



        return Optional.empty();

        // TODO Auto-generated method stub
    }

    @Override
    @Transactional
    public void eliminarCursoUsuarioPorId(Long id) {
        // TODO Auto-generated method stub
        cursoRepository.eliminarCursoUsuarioPorId(id);}

  
}
