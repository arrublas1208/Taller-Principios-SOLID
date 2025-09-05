public class Administrativo implements MiembroUniversidad, Administrable {
    private String nombre;
    private String identificacion;
    private String area;
    private String cargo;
    
    public Administrativo(String nombre, String identificacion, String area, String cargo) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.area = area;
        this.cargo = cargo;
    }
    
    @Override
    public String getNombre() {
        return nombre;
    }
    
    @Override
    public String getIdentificacion() {
        return identificacion;
    }
    
    @Override
    public String getRol() {
        return "ADMINISTRATIVO";
    }
    
    // Implementación de Administrable
    @Override
    public void administrar() {
        System.out.println(nombre + " (" + cargo + ") está administrando el área de " + area);
    }
    
    @Override
    public void gestionarRecursos() {
        System.out.println(nombre + " está gestionando recursos en " + area);
    }
    
    // Métodos específicos de Administrativo
    public String getArea() {
        return area;
    }
    
    public String getCargo() {
        return cargo;
    }
}