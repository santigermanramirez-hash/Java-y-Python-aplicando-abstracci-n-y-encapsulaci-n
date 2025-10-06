package billetera;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class Billetera {
    private BigDecimal saldo = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

    public synchronized String depositar(BigDecimal monto) {
        if (monto == null || monto.signum() < 0) return "Monto inválido (no negativos).";
        if (monto.signum() == 0) return "No se deposita $0.00.";
        saldo = saldo.add(monto).setScale(2, RoundingMode.HALF_UP);
        return "Depósito OK. Saldo: $" + saldo.toPlainString();
    }
    public synchronized String retirar(BigDecimal monto) {
        if (monto == null || monto.signum() < 0) return "Monto inválido (no negativos).";
        if (monto.signum() == 0) return "No se retira $0.00.";
        if (monto.compareTo(saldo) > 0) return "Fondos insuficientes. Saldo: $" + saldo.toPlainString();
        saldo = saldo.subtract(monto).setScale(2, RoundingMode.HALF_UP);
        return "Retiro OK. Saldo: $" + saldo.toPlainString();
    }
    public synchronized BigDecimal verSaldo() { return saldo; }
}
