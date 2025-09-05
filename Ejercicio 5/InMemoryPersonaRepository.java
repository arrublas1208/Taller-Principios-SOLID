public class InMemoryPersonaRepository implements PersonaRepository {
    private Map<String, Persona> personas = new HashMap<>();
    
    @Override
    public void guardar(Persona persona) {
        personas.put(persona.getId(), persona);
        System.out.println("Persona guardada en memoria: " + persona.getNombre());
    }
    
    @Override
    public void eliminar(String id) {
        Persona persona = personas.remove(id);
        if (persona != null) {
            System.out.println("Persona eliminada de memoria: " + persona.getNombre());
        }
    }
    
    @Override
    public Persona buscarPorId(String id) {
        return personas.get(id);
    }
    
    @Override
    public List<Persona> buscarTodos() {
        return new ArrayList<>(personas.values());
    }
    
    @Override
    public boolean existe(String id) {
        return personas.containsKey(id);
    }
}