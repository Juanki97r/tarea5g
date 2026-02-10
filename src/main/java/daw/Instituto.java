package daw;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Instituto {
    
    private String nombre;
    private Set<Alumnos> alumnos;
    private Set<Cursos> cursos;
    private List<Cursos> cursosPorAlumno;
    private Map<String,List<Cursos>> matriculacion;
    
    public Instituto (String nombre,List<Alumnos> alumnos, List<Cursos> cursos){
        this.nombre = nombre;
        this.alumnos = new HashSet<>(alumnos);
        this.cursos = new HashSet<>(cursos);
        this.matriculacion =new HashMap<>();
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

    public Set<Alumnos> getAlumnos() {
        return alumnos;
    }

    public void setAlumnos(HashSet<Alumnos> alumnos) {
        this.alumnos = alumnos;
    }

    public Set<Cursos> getCursos() {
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
        Iterator<Cursos> iterador = cursosPorAlumno.iterator();
        Cursos cursoref = new Cursos();
        if (matriculacion.get(idAlumno).contains(curso)) {
           
            while(iterador.hasNext()){
            cursoref = iterador.next();
            if(cursoref.equals(curso)){
                iterador.remove();
                return true;
            }
        }
        }
        

        return false;
    }

    public List<Cursos> listadoCursos(String id){
        return matriculacion.get(id);
    }

    public List<Alumnos> listaAlumnosPorCurso(String idCurso){
        List<Alumnos> listaAlumnos = new ArrayList<>();
        Cursos cursoRef = new Cursos(idCurso);
        Alumnos alumnoRef = new Alumnos();
        
        
        for(int i=0; i<matriculacion.size();i++){
        
            
            if(matriculacion.values().contains(cursoRef)){
            
           
        }
        }
       
        
        return listaAlumnos;
    }


    public Map<Set<Cursos>,Set<Alumnos>> listaCursosYalumnos(){
        Map<Set<Cursos>,Set<Alumnos>> lista = new HashMap<>();
        lista.put(cursos, alumnos);
        return lista;
    }
}
