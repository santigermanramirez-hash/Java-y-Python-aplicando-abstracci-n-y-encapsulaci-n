package tareas;

public class TareaVista {
    private final int id;
    private final String titulo;
    private final String descripcion;
    private final boolean hecha;

    public TareaVista(int id, String titulo, String descripcion, boolean hecha) {
        this.id=id; this.titulo=titulo; this.descripcion=descripcion; this.hecha=hecha;
    }
    public int getId(){ return id; }
    public String getTitulo(){ return titulo; }
    public String getDescripcion(){ return descripcion; }
    public boolean isHecha(){ return hecha; }
}
