import java.util.ArrayList;
import java.util.List;

public class Universidad {
    private String nombre;
    private List<ParticipanteUniversidad> miembros; // Solo miembros regulares
    private List<Participante> participantesActividades; // Todos los participantes
    private List<Actividad> actividades;
    private NotificationService notificationService;
    
    public Universidad(String nombre, NotificationService notificationService) {
        this.nombre = nombre;
        this.miembros = new ArrayList<>();
        this.participantesActividades = new ArrayList<>();
        this.actividades = new ArrayList<>();
        this.notificationService = notificationService;
    }
    
    // Solo para miembros regulares de la universidad
    public void agregarMiembro(ParticipanteUniversidad miembro) {
        miembros.add(miembro);
        participantesActividades.add(miembro); // También puede participar en actividades
        
        String message = "Se ha agregado a " + miembro.getNombre() + " como miembro de la universidad";
        notificationService.notify(message);
    }
    
    // Para registrar participantes en actividades (incluye visitantes externos)
    public void registrarParticipanteActividad(Participante participante) {
        if (!participantesActividades.contains(participante)) {
            participantesActividades.add(participante);
            
            String message = participante.getNombre() + " se ha registrado para participar en actividades";
            notificationService.notify(message);
        }
    }
    
    public void registrarActividad(Actividad actividad) {
        actividades.add(actividad);
        String message = "Se ha registrado la actividad: " + actividad.getDescripcion();
        notificationService.notify(message);
    }
    
    public void agregarParticipanteAActividad(Participante participante, Actividad actividad) {
        if (actividades.contains(actividad) && participantesActividades.contains(participante)) {
            participante.participar(actividad);
            String message = participante.getNombre() + " participa en " + actividad.getNombre();
            notificationService.notify(message);
        }
    }
    
    // Getters
    public List<ParticipanteUniversidad> getMiembros() {
        return new ArrayList<>(miembros);
    }
    
    public List<Participante> getParticipantesActividades() {
        return new ArrayList<>(participantesActividades);
    }
    
    public List<Actividad> getActividades() {
        return new ArrayList<>(actividades);
    }
    
    public int getTotalMiembros() {
        return miembros.size();
    }
    
    public int getTotalParticipantesActividades() {
        return participantesActividades.size();
    }
    
    public int getTotalVisitantesExternos() {
        return (int) participantesActividades.stream()
                .filter(p -> p.getTipoParticipante().equals("VISITANTE_EXTERNO"))
                .count();
    }
}