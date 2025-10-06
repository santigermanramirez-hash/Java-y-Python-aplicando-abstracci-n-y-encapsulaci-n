package notificaciones;

import java.util.Scanner;

public class NotificacionesCLI {
    private final ServicioNotificaciones servicio = new ServicioNotificaciones();

    public void ejecutar(Scanner sc) {
        while (true){
            System.out.println("\n=== NOTIFICACIONES ===");
            System.out.println("1) Agregar canal Email");
            System.out.println("2) Agregar canal SMS");
            System.out.println("3) Agregar canal Push");
            System.out.println("4) Enviar notificación");
            System.out.println("5) Ver canales");
            System.out.println("9) Volver");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();

            switch (op){
                case "1" -> {
                    System.out.print("SMTP user: "); String u = sc.nextLine().trim();
                    System.out.print("SMTP pass: "); String p = sc.nextLine().trim();
                    servicio.agregar(new NotificadorEmail(u, p));
                    System.out.println("Email agregado.");
                }
                case "2" -> {
                    System.out.print("SMS token: "); String t = sc.nextLine().trim();
                    servicio.agregar(new NotificadorSms(t));
                    System.out.println("SMS agregado.");
                }
                case "3" -> {
                    System.out.print("Push appKey: "); String k = sc.nextLine().trim();
                    servicio.agregar(new NotificadorPush(k));
                    System.out.println("Push agregado.");
                }
                case "4" -> {
                    System.out.print("Destinatario: "); String to = sc.nextLine().trim();
                    System.out.print("Mensaje: "); String msg = sc.nextLine();
                    servicio.notificarATodos(to, msg);
                }
                case "5" -> servicio.verCanales().forEach(c -> System.out.println("- " + c.nombre()));
                case "9" -> { return; }
                default -> System.out.println("Opción inválida.");
            }
        }
    }
}
