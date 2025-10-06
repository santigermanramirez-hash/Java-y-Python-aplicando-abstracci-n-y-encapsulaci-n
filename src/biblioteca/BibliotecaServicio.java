package biblioteca;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

public final class BibliotecaServicio {
    private final Map<Integer, Libro> libros = new LinkedHashMap<>();
    private int sec = 1;
    private final int multaDiaria = 50;

    public Libro agregar(String titulo){
        Libro b = new Libro(sec++, titulo);
        libros.put(b.getId(), b);
        return b;
    }
    public List<Libro> listar(){ return List.copyOf(libros.values()); }

    public String reservar(int id){
        Libro b = libros.get(id);
        if (b==null) return "No existe el libro " + id + ".";
        if (b.getEstado()!=EstadoLibro.DISPONIBLE) return "No se puede reservar: estado " + b.getEstado();
        b.reservar(); return "Reservado: " + b.getTitulo();
    }
    public String cancelarReserva(int id){
        Libro b = libros.get(id);
        if (b==null) return "No existe el libro " + id + ".";
        if (b.getEstado()!=EstadoLibro.RESERVADO) return "No está reservado.";
        b.cancelarReserva(); return "Reserva cancelada.";
    }
    public String prestar(int id, int dias){
        if (dias<=0) return "Días inválidos (>0).";
        Libro b = libros.get(id);
        if (b==null) return "No existe el libro " + id + ".";
        if (b.getEstado()==EstadoLibro.RESERVADO) return "No se puede prestar: está reservado.";
        if (b.getEstado()==EstadoLibro.PRESTADO) return "Ya está prestado.";
        LocalDate due = LocalDate.now().plusDays(dias);
        b.prestar(due); return "Prestado hasta " + due;
    }
    public String devolver(int id, LocalDate fechaDev){
        Libro b = libros.get(id);
        if (b==null) return "No existe el libro " + id + ".";
        if (b.getEstado()!=EstadoLibro.PRESTADO) return "No se puede devolver: no está prestado.";
        LocalDate due = b.getVence();
        b.devolver();
        if (fechaDev.isAfter(due)){
            long atraso = ChronoUnit.DAYS.between(due, fechaDev);
            long multa = atraso * multaDiaria;
            return "Devuelto con atraso ("+atraso+" días). Multa: $"+multa;
        }
        return "Devuelto a tiempo. Sin multa.";
    }
}
