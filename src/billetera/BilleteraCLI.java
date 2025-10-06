package billetera;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class BilleteraCLI {
    private final Billetera billetera = new Billetera();

    public void ejecutar(Scanner sc) {
        while (true) {
            System.out.println("\n=== BILLETERA ===");
            System.out.println("1) Depositar");
            System.out.println("2) Retirar");
            System.out.println("3) Ver saldo");
            System.out.println("9) Volver");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();
            switch (op) {
                case "1" -> depositar(sc);
                case "2" -> retirar(sc);
                case "3" -> System.out.println("Saldo: $" + billetera.verSaldo().setScale(2, RoundingMode.HALF_UP));
                case "9" -> { return; }
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    private void depositar(Scanner sc) {
        BigDecimal m = leerMonto(sc, "Monto a depositar: ");
        if (m != null) System.out.println(billetera.depositar(m));
    }
    private void retirar(Scanner sc) {
        BigDecimal m = leerMonto(sc, "Monto a retirar: ");
        if (m != null) System.out.println(billetera.retirar(m));
    }
    private BigDecimal leerMonto(Scanner sc, String prompt) {
        System.out.print(prompt);
        String s = sc.nextLine().trim().replace(',', '.');
        try { return new BigDecimal(s).setScale(2, RoundingMode.HALF_UP); }
        catch (NumberFormatException e) { System.out.println("Monto no válido."); return null; }
    }
}
