public class InMemoryActividadRepository implements ActividadRepository {
    private Map<String, Actividad> actividades = new HashMap<>();
    
    @Override
    public void guardar(Actividad actividad) {
        actividades.put(actividad.getId(), actividad);
        System.out.println("Actividad guardada en memoria: " + actividad.getNombre());
    }
    
    @Override
    public void eliminar(String id) {
        Actividad actividad = actividades.remove(id);
        if (actividad != null) {
            System.out.println("Actividad eliminada de memoria: " + actividad.getNombre());
        }
    }
    
    @Override
    public Actividad buscarPorId(String id) {
        return actividades.get(id);
    }
    
    @Override
    public List<Actividad> buscarTodos() {
        return new ArrayList<>(actividades.values());
    }
    
    @Override
    public boolean existe(String id) {
        return actividades.containsKey(id);
    }
}