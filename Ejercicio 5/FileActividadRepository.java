public class FileActividadRepository implements ActividadRepository {
    private String archivoPath;
    
    public FileActividadRepository(String archivoPath) {
        this.archivoPath = archivoPath;
        System.out.println("Inicializando repositorio de actividades en archivo: " + archivoPath);
    }
    
    @Override
    public void guardar(Actividad actividad) {
        System.out.println("Guardando actividad en archivo " + archivoPath + ": " + actividad.getNombre());
    }
    
    @Override
    public void eliminar(String id) {
        System.out.println("Eliminando actividad del archivo " + archivoPath + ": ID " + id);
    }
    
    @Override
    public Actividad buscarPorId(String id) {
        System.out.println("Buscando actividad en archivo " + archivoPath + ": ID " + id);
        return null;
    }
    
    @Override
    public List<Actividad> buscarTodos() {
        System.out.println("Leyendo todas las actividades del archivo " + archivoPath);
        return new ArrayList<>();
    }
    
    @Override
    public boolean existe(String id) {
        System.out.println("Verificando existencia en archivo " + archivoPath + ": ID " + id);
        return false;
    }
}