public class Universidad {
    private String nombre;
    private PersonaRepository personaRepository;
    private ActividadRepository actividadRepository;
    private NotificationService notificationService;
    
    // Inyección de dependencias por constructor
    public Universidad(String nombre, 
                      PersonaRepository personaRepository, 
                      ActividadRepository actividadRepository,
                      NotificationService notificationService) {
        this.nombre = nombre;
        this.personaRepository = personaRepository;
        this.actividadRepository = actividadRepository;
        this.notificationService = notificationService;
    }
    
    // Métodos para gestionar personas
    public void agregarPersona(Persona persona) {
        personaRepository.guardar(persona);
        notificationService.notify("Persona agregada: " + persona.getNombre());
    }
    
    public void eliminarPersona(String id) {
        Persona persona = personaRepository.buscarPorId(id);
        if (persona != null) {
            personaRepository.eliminar(id);
            notificationService.notify("Persona eliminada: " + persona.getNombre());
        }
    }
    
    public Persona buscarPersona(String id) {
        return personaRepository.buscarPorId(id);
    }
    
    public List<Persona> listarPersonas() {
        return personaRepository.buscarTodos();
    }
    
    // Métodos para gestionar actividades
    public void registrarActividad(Actividad actividad) {
        actividadRepository.guardar(actividad);
        notificationService.notify("Actividad registrada: " + actividad.getNombre());
    }
    
    public void eliminarActividad(String id) {
        Actividad actividad = actividadRepository.buscarPorId(id);
        if (actividad != null) {
            actividadRepository.eliminar(id);
            notificationService.notify("Actividad eliminada: " + actividad.getNombre());
        }
    }
    
    public Actividad buscarActividad(String id) {
        return actividadRepository.buscarPorId(id);
    }
    
    public List<Actividad> listarActividades() {
        return actividadRepository.buscarTodos();
    }
    
    // Getters
    public String getNombre() {
        return nombre;
    }
    
    public PersonaRepository getPersonaRepository() {
        return personaRepository;
    }
    
    public ActividadRepository getActividadRepository() {
        return actividadRepository;
    }
    
    // Setters para cambiar repositorios en tiempo de ejecución
    public void setPersonaRepository(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }
    
    public void setActividadRepository(ActividadRepository actividadRepository) {
        this.actividadRepository = actividadRepository;
    }
}