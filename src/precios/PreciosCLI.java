package precios;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalTime;
import java.util.Scanner;

public class PreciosCLI {
    private final MotorPrecios motor = new MotorPrecios();

    public void ejecutar(Scanner sc) {
        while (true){
            System.out.println("\n=== PRECIOS ===");
            System.out.println("1) Agregar regla: % descuento");
            System.out.println("2) Agregar regla: 2x1");
            System.out.println("3) Agregar regla: Happy Hour (20% 18-20)");
            System.out.println("4) Calcular precio");
            System.out.println("5) Ver reglas");
            System.out.println("9) Volver");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();

            switch (op){
                case "1" -> {
                    System.out.print("Porcentaje (ej 10): ");
                    try {
                        BigDecimal p = new BigDecimal(sc.nextLine().trim().replace(',', '.'))
                                .divide(BigDecimal.valueOf(100));
                        motor.agregar(new ReglaDescuentoPorcentaje(p));
                        System.out.println("Regla agregada.");
                    } catch (Exception e){ System.out.println("Valor inválido."); }
                }
                case "2" -> { motor.agregar(new ReglaDosPorUno()); System.out.println("Regla 2x1 agregada."); }
                case "3" -> {
                    motor.agregar(new ReglaHappyHour(LocalTime.of(18,0), LocalTime.of(20,0), BigDecimal.valueOf(0.20)));
                    System.out.println("Regla HappyHour agregada.");
                }
                case "4" -> calcular(sc);
                case "5" -> motor.verReglas().forEach(r -> System.out.println("- " + r.nombre()));
                case "9" -> { return; }
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    private void calcular(Scanner sc){
        try{
            System.out.print("Precio base: ");
            BigDecimal base = new BigDecimal(sc.nextLine().trim().replace(',', '.'));
            System.out.print("Cantidad: ");
            int qty = Integer.parseInt(sc.nextLine().trim());
            BigDecimal total = motor.calcular(base, qty).setScale(2, RoundingMode.HALF_UP);
            System.out.println("Total: $" + total);
        } catch (Exception e){ System.out.println("Datos inválidos: " + e.getMessage()); }
    }
}
