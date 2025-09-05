import java.util.Arrays;
import java.util.List;

public class SistemaPermisos {
    
    public boolean puedeRealizarAccion(MiembroUniversidad miembro, String accion) {
        switch (accion) {
            case "ESTUDIAR":
                return miembro instanceof Estudiable;
            case "ASISTIR_CLASES":
                return miembro instanceof Estudiable;
            case "ENSEÑAR":
                return miembro instanceof Enseñable;
            case "EVALUAR_ESTUDIANTES":
                return miembro instanceof Enseñable;
            case "ADMINISTRAR":
                return miembro instanceof Administrable;
            case "GESTIONAR_RECURSOS":
                return miembro instanceof Administrable;
            case "INVESTIGAR":
                return miembro instanceof Investigable;
            default:
                return false;
        }
    }
    
    public List<String> obtenerCapacidades(MiembroUniversidad miembro) {
        java.util.ArrayList<String> capacidades = new java.util.ArrayList<>();
        
        if (miembro instanceof Estudiable) {
            capacidades.addAll(Arrays.asList("ESTUDIAR", "ASISTIR_CLASES"));
        }
        if (miembro instanceof Enseñable) {
            capacidades.addAll(Arrays.asList("ENSEÑAR", "EVALUAR_ESTUDIANTES"));
        }
        if (miembro instanceof Administrable) {
            capacidades.addAll(Arrays.asList("ADMINISTRAR", "GESTIONAR_RECURSOS"));
        }
        if (miembro instanceof Investigable) {
            capacidades.add("INVESTIGAR");
        }
        
        return capacidades;
    }
    
    public void ejecutarAccionSiPermitida(MiembroUniversidad miembro, String accion) {
        if (puedeRealizarAccion(miembro, accion)) {
            switch (accion) {
                case "ESTUDIAR":
                    ((Estudiable) miembro).estudiar();
                    break;
                case "ASISTIR_CLASES":
                    ((Estudiable) miembro).asistirClases();
                    break;
                case "ENSEÑAR":
                    ((Enseñable) miembro).enseñar();
                    break;
                case "EVALUAR_ESTUDIANTES":
                    ((Enseñable) miembro).evaluarEstudiantes();
                    break;
                case "ADMINISTRAR":
                    ((Administrable) miembro).administrar();
                    break;
                case "GESTIONAR_RECURSOS":
                    ((Administrable) miembro).gestionarRecursos();
                    break;
                case "INVESTIGAR":
                    ((Investigable) miembro).investigar();
                    break;
            }
        } else {
            System.out.println(miembro.getNombre() + " no tiene permiso para: " + accion);
        }
    }
}