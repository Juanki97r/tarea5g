package daw;

public class Cursos {
    
    private String nombre;
    private String id;
    private int numHoras;


    public Cursos(String nombre,String id, int numHoras){
        this.nombre=nombre;
        this.id=id;
        this.numHoras=numHoras;
    }

    public Cursos(){

    }
    
    public Cursos(String id) {
        this.id = id;
    }

    //getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getNumHoras() {
        return numHoras;
    }

    public void setNumHoras(int numHoras) {
        this.numHoras = numHoras;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Cursos other = (Cursos) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }

    //toString
    public String toString() {
        return "Cursos [nombre=" + nombre + ", id=" + id + ", numHoras=" + numHoras + "]";
    }

    

    
    
}
