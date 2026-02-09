package daw;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public class Instituto {
    
    private String nombre;
    private HashSet<Alumnos> alumnos;
    private HashSet<Cursos> cursos;
    private List<Cursos> cursosPorAlumno;
    private Map<String,List<Cursos>> matriculacion = new HashMap<>();
    
    public Instituto (String nombre,HashSet<Alumnos> alumnos, HashSet<Cursos> cursos){
        this.nombre = nombre;
        this.alumnos = alumnos;
        this.cursos = cursos;
    }
    
    //constructor vacio
    public Instituto (){

    }

    //getters y setters
    
    public String getNombre() {
        return nombre;
    }

    public List<Cursos> getCursosPorAlumno() {
        return cursosPorAlumno;
    }

    public void setCursosPorAlumno() {
        this.cursosPorAlumno = new ArrayList<>();
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public HashSet<Alumnos> getAlumnos() {
        return alumnos;
    }

    public void setAlumnos(HashSet<Alumnos> alumnos) {
        this.alumnos = alumnos;
    }

    public HashSet<Cursos> getCursos() {
        return cursos;
    }

    public void setCursos(HashSet<Cursos> cursos) {
        this.cursos = cursos;
    }
    
    public boolean matricular(String idAlumno, Cursos curso){
       Alumnos refAlumno = new Alumnos(idAlumno);
       setCursosPorAlumno();

        if(alumnos.contains(refAlumno) && cursos.contains(curso)){
            cursosPorAlumno.add(curso);
            matriculacion.put(idAlumno, cursosPorAlumno );
            return true;

        }
        return false;

        
    }

    public boolean desmatricular(String idAlumno, Cursos curso){
        
    }

}
