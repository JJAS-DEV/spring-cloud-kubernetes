package com.cursos.msvc_cursos.entity;

import java.util.ArrayList;
import java.util.List;


import com.cursos.msvc_cursos.models.Usuario;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotEmpty;



@Entity 
@Table (name = "cursos")
public class Curso {
    @Id 
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;
    @NotEmpty 
    private String nombre;
    @OneToMany (cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn (name="curso_id")
    private  List<CursoUsuario> cursoUsuarios;


    @Transient 
    private List<Usuario> usuarios;

    

     
    public Curso() {

        cursoUsuarios= new ArrayList<>();
        usuarios= new ArrayList<>();

    }
    
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public List<CursoUsuario> getCursoUsuarios() {
        return cursoUsuarios;
    }

    public void  addCursoUsuario(CursoUsuario cursoUsuario){
        cursoUsuarios.add(cursoUsuario);
    }
    public  void  removeCursoUsurio(CursoUsuario cursoUsuario){
        cursoUsuarios.remove(cursoUsuario);
    }


    public void setCursoUsuarios(List<CursoUsuario> cursoUsuarios) {
        this.cursoUsuarios = cursoUsuarios;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }


     


    
    

}
