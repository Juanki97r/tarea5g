package daw;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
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
    
    
    public Map<String, List<Cursos>> getMatriculacion() {
        return matriculacion;
    }

    public void setMatriculacion(Map<String, List<Cursos>> matriculacion) {
        this.matriculacion = matriculacion;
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
        /*Iterator es un objeto que nos permite recorrer cualquier
        tipo de coleccion */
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
        return matriculacion.getOrDefault(id, new ArrayList<Cursos>());
    }

    public List<Alumnos> listaAlumnosPorCurso(String idCurso){
        List<Alumnos> listaAlumnos = new ArrayList<>();
        Cursos cursoRef = new Cursos(idCurso);
        
    
        
        for(Map.Entry<String, List<Cursos>> p : matriculacion.entrySet()){
            //recorro el map de alumnos y matriculas
            String idAlumno = p.getKey(); //cojo el id del alumno


        }
        

       
        
        return listaAlumnos;
    }


    public Map<Set<Cursos>,Set<Alumnos>> listaCursosYalumnos(){
        Map<Set<Cursos>,Set<Alumnos>> lista = new HashMap<>();
        lista.put(cursos, alumnos);
        return lista;
    }

    @Override
    public String toString() {
        return "Instituto [nombre=" + nombre + ", matriculacion=" + matriculacion + "]";
    }

    public Map<String, Integer> totalHorasPorAlumno(Map<String, List<Cursos>> lista){
        Map<String, Integer> horas = new HashMap<>();

        











        return horas; 
    }

    
}
