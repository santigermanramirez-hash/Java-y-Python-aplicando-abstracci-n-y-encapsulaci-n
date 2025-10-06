package tareas;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public final class GestorTareas {
    private final Map<Integer, Tarea> tareas = new LinkedHashMap<>();
    private final AtomicInteger sec = new AtomicInteger(1);

    public TareaVista agregar(String titulo, String desc) {
        Tarea t = new Tarea(sec.getAndIncrement(), titulo, desc);
        tareas.put(t.getId(), t);
        return t.aVista();
    }
    public String marcarHecha(int id) {
        Tarea t = tareas.get(id);
        if (t == null) return "No existe la tarea " + id + ".";
        if (!t.marcarHecha()) return "La tarea #" + id + " ya estaba hecha.";
        return "Tarea #" + id + " marcada como HECHA.";
    }
    public String eliminar(int id) {
        Tarea t = tareas.remove(id);
        return (t == null) ? "No existe la tarea " + id + "." : "Tarea #" + id + " eliminada.";
    }
    public List<TareaVista> listar() {
        return tareas.values().stream().map(Tarea::aVista).collect(Collectors.toUnmodifiableList());
    }
    public int cantidad() { return tareas.size(); }
}
