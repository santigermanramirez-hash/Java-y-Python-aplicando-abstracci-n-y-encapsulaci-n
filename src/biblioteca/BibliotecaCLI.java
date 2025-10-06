package biblioteca;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class BibliotecaCLI {
    private final BibliotecaServicio svc = new BibliotecaServicio();

    public void ejecutar(Scanner sc) {
        if (svc.listar().isEmpty()){
            svc.agregar("Clean Code");
            svc.agregar("El Quijote");
            svc.agregar("Patrones de Diseño");
        }
        while (true){
            System.out.println("\n=== BIBLIOTECA ===");
            System.out.println("1) Listar");
            System.out.println("2) Reservar");
            System.out.println("3) Cancelar reserva");
            System.out.println("4) Prestar");
            System.out.println("5) Devolver (hoy)");
            System.out.println("9) Volver");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();
            switch (op){
                case "1" -> listar();
                case "2" -> { int id=leerEntero(sc,"ID: "); System.out.println(svc.reservar(id)); }
                case "3" -> { int id=leerEntero(sc,"ID: "); System.out.println(svc.cancelarReserva(id)); }
                case "4" -> { int id=leerEntero(sc,"ID: "); int d=leerEntero(sc,"Días: "); System.out.println(svc.prestar(id,d)); }
                case "5" -> { int id=leerEntero(sc,"ID: "); System.out.println(svc.devolver(id, LocalDate.now())); }
                case "9" -> { return; }
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    private void listar(){
        List<Libro> list = svc.listar();
        if (list.isEmpty()) { System.out.println("Sin libros."); return; }
        for (Libro b: list){
            String extra = (b.getEstado()==EstadoLibro.PRESTADO) ? (" (vence: "+b.getVence()+")") : "";
            System.out.printf("#%d [%s] %s%s%n", b.getId(), b.getEstado(), b.getTitulo(), extra);
        }
    }
    private int leerEntero(Scanner sc, String p){
        while(true){ System.out.print(p);
            try{ return Integer.parseInt(sc.nextLine().trim()); } catch(Exception e){ System.out.println("Número inválido."); }
        }
    }
}

