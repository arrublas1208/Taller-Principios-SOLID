public class UniversidadConsolePresenter implements UniversidadPresenter {
    @Override
    public void mostrarInformacion(Universidad universidad) {
        System.out.println("--- Información de la Universidad: " + universidad.getNombre() + " ---");
        
        // Mostrar participantes
        System.out.println("\nParticipantes:");
        for (Persona participante : universidad.getParticipantes()) {
            System.out.println("- " + participante.getNombre());
        }
        
        // Mostrar actividades
        System.out.println("\nActividades:");
        for (Actividad actividad : universidad.getActividades()) {
            System.out.println("- " + actividad.getNombre());
        }
        
        System.out.println("Total participantes: " + universidad.getParticipantes().size());
        System.out.println("Total actividades: " + universidad.getActividades().size());
    }
}