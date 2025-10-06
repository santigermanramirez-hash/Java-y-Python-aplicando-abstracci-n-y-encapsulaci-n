package api;

import java.util.Scanner;

public class ClienteApiCLI {
    public void ejecutar(Scanner sc) {
        ClienteApi c;
        try {
            System.out.print("Base URL (ej: https://api.ejemplo.com/ok): ");
            String url = sc.nextLine().trim();
            System.out.print("apiKey: ");
            String key = sc.nextLine().trim();
            c = new ClienteApi(url, key);
            System.out.println("Cliente creado: " + c);
        } catch (IllegalArgumentException e) {
            System.out.println("Error de configuración: " + e.getMessage());
            return;
        }

        while (true){
            System.out.println("\n=== API ===");
            System.out.println("1) GET /recurso");
            System.out.println("2) GET /404");
            System.out.println("3) GET /timeout");
            System.out.println("9) Volver");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();
            if ("9".equals(op)) { c.cerrar(); return; }

            String path = switch (op) { case "1"->"/recurso"; case "2"->"/404"; case "3"->"/timeout"; default -> null; };
            if (path==null) { System.out.println("Opción inválida."); continue; }

            try { System.out.println("Respuesta: " + c.get(path)); }
            catch (ErrorApi e) { System.out.println("Error API: " + e.getMessage()); }
        }
    }
}

