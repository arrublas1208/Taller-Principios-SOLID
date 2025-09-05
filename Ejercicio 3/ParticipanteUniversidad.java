public class ParticipanteUniversidad implements Participante {
    private String nombre;
    private String email;
    private String telefono;
    private String matricula;
    private String departamento;
    
    public ParticipanteUniversidad(String nombre, String email, String telefono, 
                                  String matricula, String departamento) {
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.matricula = matricula;
        this.departamento = departamento;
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
        System.out.println(nombre + " participa en " + actividad.getNombre() + " como miembro de la universidad");
    }
    
    @Override
    public String getTipoParticipante() {
        return "MIEMBRO_UNIVERSIDAD";
    }
    
    // Métodos específicos de ParticipanteUniversidad
    public String getMatricula() {
        return matricula;
    }
    
    public String getDepartamento() {
        return departamento;
    }
    
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
}