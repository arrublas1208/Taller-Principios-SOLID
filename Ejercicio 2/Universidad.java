import java.util.ArrayList;
import java.util.List;

public class Universidad {
    private String nombre;
    private List<Persona> participantes;
    private List<Actividad> actividades;
    private NotificationService notificationService;
    
    public Universidad(String nombre, NotificationService notificationService) {
        this.nombre = nombre;
        this.participantes = new ArrayList<>();
        this.actividades = new ArrayList<>();
        this.notificationService = notificationService;
    }
    
    // Setter para cambiar el servicio de notificación en tiempo de ejecución
    public void setNotificationService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }
    
    public void agregarParticipante(Persona persona) {
        participantes.add(persona);
        String message = "Se ha agregado a " + persona.getNombre() + " a la universidad " + nombre;
        notificationService.notify(message);
    }
    
    public void registrarActividad(Actividad actividad) {
        actividades.add(actividad);
        String message = "Se ha registrado la actividad: " + actividad.getDescripcion();
        notificationService.notify(message);
    }
    
    public void removerParticipante(Persona persona) {
        participantes.remove(persona);
        String message = "Se ha removido a " + persona.getNombre() + " de la universidad " + nombre;
        notificationService.notify(message);
    }
    
    // Getters
    public String getNombre() {
        return nombre;
    }
    
    public List<Persona> getParticipantes() {
        return new ArrayList<>(participantes);
    }
    
    public List<Actividad> getActividades() {
        return new ArrayList<>(actividades);
    }
    
    public NotificationService getNotificationService() {
        return notificationService;
    }
}