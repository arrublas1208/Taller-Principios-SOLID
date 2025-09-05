public interface Participante {
    String getNombre();
    String getEmail();
    String getTelefono();
    void participar(Actividad actividad);
    String getTipoParticipante();
}