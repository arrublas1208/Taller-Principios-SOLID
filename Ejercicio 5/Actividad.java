public class Actividad {
    private String id;
    private String nombre;
    private String descripcion;
    
    public Actividad(String id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }
    
    public String getId() {
        return id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    @Override
    public String toString() {
        return "Actividad{id='" + id + "', nombre='" + nombre + "', descripcion='" + descripcion + "'}";
    }
}