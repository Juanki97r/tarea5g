package daw;

public class Alumnos {
    private String id;
    private String nombreAlumno;
    private String nif;



    public Alumnos(String id, String nombre, String nif){
        this.id=id;
        this.nombreAlumno=nombre;
        this.nif=nif;
    }
   
    public Alumnos(){
    
    }

    public Alumnos (String id){
        this.id=id;
    }

    //getters y setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombreAlumno() {
        return nombreAlumno;
    }

    public void setNombreAlumno(String nombreAlumno) {
        this.nombreAlumno = nombreAlumno;
    }

    public String getNIF() {
        return nif;
    }

    //toString
    public String toString() {
        return "Alumnos [id=" + id + ", nombreAlumno=" + nombreAlumno + ", NIF=" + nif + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }

    

    
    

}
