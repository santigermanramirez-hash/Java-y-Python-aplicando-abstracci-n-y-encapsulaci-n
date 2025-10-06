import billetera.BilleteraCLI;
import tareas.TareasCLI;
import biblioteca.BibliotecaCLI;
import api.ClienteApiCLI;
import precios.PreciosCLI;
import notificaciones.NotificacionesCLI;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1) Billetera digital mínima");
            System.out.println("2) Gestor de tareas con privacidad");
            System.out.println("3) Biblioteca con estados y multas");
            System.out.println("4) Cliente de API (simulado, seguro)");
            System.out.println("5) Motor de precios (Strategy)");
            System.out.println("6) Notificaciones extensible (OCP)");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();

            switch (op) {
                case "1" -> new BilleteraCLI().ejecutar(sc);
                case "2" -> new TareasCLI().ejecutar(sc);
                case "3" -> new BibliotecaCLI().ejecutar(sc);
                case "4" -> new ClienteApiCLI().ejecutar(sc);
                case "5" -> new PreciosCLI().ejecutar(sc);
                case "6" -> new NotificacionesCLI().ejecutar(sc);
                case "0" -> { System.out.println("¡Nos vemos!"); return; }
                default -> System.out.println("Opción inválida.");
            }
        }
    }
}
