public class Profesor implements MiembroUniversidad, Enseñable, Investigable {
    private String nombre;
    private String identificacion;
    private String departamento;
    private String especialidad;
    
    public Profesor(String nombre, String identificacion, String departamento, String especialidad) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.departamento = departamento;
        this.especialidad = especialidad;
    }
    
    @Override
    public String getNombre() {
        return nombre;
    }
    
    @Override
    public String getIdentificacion() {
        return identificacion;
    }
    
    @Override
    public String getRol() {
        return "PROFESOR";
    }
    
    // Implementación de Enseñable
    @Override
    public void enseñar() {
        System.out.println("Profesor " + nombre + " está enseñando " + especialidad);
    }
    
    @Override
    public void evaluarEstudiantes() {
        System.out.println("Profesor " + nombre + " está evaluando estudiantes");
    }
    
    // Implementación de Investigable
    @Override
    public void investigar() {
        System.out.println("Profesor " + nombre + " está investigando sobre " + especialidad);
    }
    
    // Métodos específicos de Profesor
    public String getDepartamento() {
        return departamento;
    }
    
    public String getEspecialidad() {
        return especialidad;
    }
}