public class Investigador implements MiembroUniversidad, Investigable {
    private String nombre;
    private String identificacion;
    private String instituto;
    private String lineaInvestigacion;
    
    public Investigador(String nombre, String identificacion, String instituto, String lineaInvestigacion) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.instituto = instituto;
        this.lineaInvestigacion = lineaInvestigacion;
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
        return "INVESTIGADOR";
    }
    
    // Implementación de Investigable
    @Override
    public void investigar() {
        System.out.println("Investigador " + nombre + " está investigando: " + lineaInvestigacion);
    }
    
    // Métodos específicos de Investigador
    public String getInstituto() {
        return instituto;
    }
    
    public String getLineaInvestigacion() {
        return lineaInvestigacion;
    }
}