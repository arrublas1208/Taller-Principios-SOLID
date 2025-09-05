public interface PersonaRepository {
    void guardar(Persona persona);
    void eliminar(String id);
    Persona buscarPorId(String id);
    List<Persona> buscarTodos();
    boolean existe(String id);
}