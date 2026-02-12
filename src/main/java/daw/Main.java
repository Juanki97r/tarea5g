package daw;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        Alumnos a1 = new Alumnos("1", "Juan Carlos", "09079907J");
        Cursos matematicas = new Cursos("matematicas", "1", 40);
        List<Alumnos> listaAlumnos = new ArrayList<>();
        List<Cursos> listaCursos= new ArrayList<>();
        listaAlumnos.add(a1);
        listaCursos.add(matematicas);

        
        Instituto marAlboran = new Instituto("Mar de Alboran", listaAlumnos    ,listaCursos);

        marAlboran.matricular("1", matematicas);
        System.out.println(marAlboran.listadoCursos("1"));
        System.out.println(marAlboran);
        marAlboran.desmatricular("1", matematicas);
        System.out.println(marAlboran);
        System.out.println(marAlboran.listadoCursos("1"));
        marAlboran.totalHorasPorAlumno(marAlboran.getMatriculacion());
    }
}