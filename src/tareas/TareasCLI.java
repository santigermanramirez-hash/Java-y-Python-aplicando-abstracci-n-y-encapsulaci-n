package tareas;

import java.util.List;
import java.util.Scanner;

public class TareasCLI {
    private final GestorTareas gestor = new GestorTareas();

    public void ejecutar(Scanner sc) {
        while (true) {
            System.out.println("\n=== TAREAS ===");
            System.out.println("1) Agregar");
            System.out.println("2) Listar");
            System.out.println("3) Marcar hecha");
            System.out.println("4) Eliminar");
            System.out.println("9) Volver");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();
            switch (op) {
                case "1" -> agregar(sc);
                case "2" -> listar();
                case "3" -> marcar(sc);
                case "4" -> eliminar(sc);
                case "9" -> { return; }
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    private void agregar(Scanner sc) {
        System.out.print("Título: "); String t = sc.nextLine();
        System.out.print("Descripción (opcional): "); String d = sc.nextLine();
        try { TareaVista v = gestor.agregar(t, d); System.out.println("Agregada #" + v.getId() + ": " + v.getTitulo()); }
        catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }
    }
    private void listar() {
        List<TareaVista> list = gestor.listar();
        if (list.isEmpty()) { System.out.println("No hay tareas."); return; }
        for (TareaVista v : list) {
            System.out.printf("#%d [%s] %s - %s%n", v.getId(), v.isHecha() ? "HECHA":"PENDIENTE",
                    v.getTitulo(), (v.getDescripcion()==null||v.getDescripcion().isBlank())?"(sin desc)":v.getDescripcion());
        }
        System.out.println("Total: " + gestor.cantidad());
    }
    private void marcar(Scanner sc) { System.out.print("ID: "); System.out.println(gestor.marcarHecha(leerEntero(sc))); }
    private void eliminar(Scanner sc) { System.out.print("ID: "); System.out.println(gestor.eliminar(leerEntero(sc))); }
    private int leerEntero(Scanner sc){
        while(true){ try{ return Integer.parseInt(sc.nextLine().trim()); }catch(Exception e){ System.out.print("Número inválido. ID: "); } }
    }
}

