public class Estudiante implements MiembroUniversidad, Estudiable {
    private String nombre;
    private String identificacion;
    private String carrera;
    private int semestre;
    
    public Estudiante(String nombre, String identificacion, String carrera, int semestre) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.carrera = carrera;
        this.semestre = semestre;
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
        return "ESTUDIANTE";
    }
    
    // Implementación de Estudiable
    @Override
    public void estudiar() {
        System.out.println(nombre + " está estudiando " + carrera + " (semestre " + semestre + ")");
    }
    
    @Override
    public void asistirClases() {
        System.out.println(nombre + " está asistiendo a clases");
    }
    
    // Métodos específicos de Estudiante
    public String getCarrera() {
        return carrera;
    }
    
    public int getSemestre() {
        return semestre;
    }
    
    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }
}