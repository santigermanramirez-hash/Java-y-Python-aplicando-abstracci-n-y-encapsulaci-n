package biblioteca;

import java.time.LocalDate;

public final class Libro {
    private final int id;
    private final String titulo;
    private EstadoLibro estado = EstadoLibro.DISPONIBLE;
    private LocalDate vence = null;

    public Libro(int id, String titulo) {
        if (titulo == null || titulo.isBlank()) throw new IllegalArgumentException("Título vacío.");
        this.id=id; this.titulo=titulo.trim();
    }

    public int getId(){ return id; }
    public String getTitulo(){ return titulo; }
    public EstadoLibro getEstado(){ return estado; }
    public LocalDate getVence(){ return vence; }

    void reservar(){ estado=EstadoLibro.RESERVADO; }
    void cancelarReserva(){ estado=EstadoLibro.DISPONIBLE; }
    void prestar(LocalDate fecha){ estado=EstadoLibro.PRESTADO; vence=fecha; }
    void devolver(){ estado=EstadoLibro.DISPONIBLE; vence=null; }
}
