public class VisitanteExterno implements Participante {
    private String nombre;
    private String email;
    private String telefono;
    private String institucion;
    private String motivoVisita;
    private Date fechaRegistro;
    
    public VisitanteExterno(String nombre, String email, String telefono, 
                           String institucion, String motivoVisita) {
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.institucion = institucion;
        this.motivoVisita = motivoVisita;
        this.fechaRegistro = new Date();
    }
    
    @Override
    public String getNombre() {
        return nombre;
    }
    
    @Override
    public String getEmail() {
        return email;
    }
    
    @Override
    public String getTelefono() {
        return telefono;
    }
    
    @Override
    public void participar(Actividad actividad) {
        System.out.println(nombre + " participa en " + actividad.getNombre() + " como visitante externo");
    }
    
    @Override
    public String getTipoParticipante() {
        return "VISITANTE_EXTERNO";
    }
    
    // Métodos específicos de VisitanteExterno
    public String getInstitucion() {
        return institucion;
    }
    
    public String getMotivoVisita() {
        return motivoVisita;
    }
    
    public Date getFechaRegistro() {
        return fechaRegistro;
    }
    
    public void setInstitucion(String institucion) {
        this.institucion = institucion;
    }
    
    public void setMotivoVisita(String motivoVisita) {
        this.motivoVisita = motivoVisita;
    }
}