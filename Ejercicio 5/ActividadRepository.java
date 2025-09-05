public interface ActividadRepository {
    void guardar(Actividad actividad);
    void eliminar(String id);
    Actividad buscarPorId(String id);
    List<Actividad> buscarTodos();
    boolean existe(String id);
}