package tareas;

import java.util.Objects;

public final class Tarea {
    private final int id;
    private final String titulo;
    private final String descripcion;
    private boolean hecha;

    public Tarea(int id, String titulo, String descripcion) {
        if (titulo == null || titulo.trim().isEmpty())
            throw new IllegalArgumentException("El título no puede estar vacío.");
        this.id = id;
        this.titulo = titulo.trim();
        this.descripcion = (descripcion == null) ? "" : descripcion.trim();
        this.hecha = false;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescripcion() { return descripcion; }
    public boolean estaHecha() { return hecha; }

    public boolean marcarHecha() { if (hecha) return false; hecha = true; return true; }

    public TareaVista aVista() { return new TareaVista(id, titulo, descripcion, hecha); }

    @Override public boolean equals(Object o){ return o instanceof Tarea t && t.id==id; }
    @Override public int hashCode(){ return Objects.hash(id); }
}
