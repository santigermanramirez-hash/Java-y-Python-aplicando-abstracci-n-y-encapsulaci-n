package precios;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalTime;

public class ReglaHappyHour implements ReglaPrecio {
    private final LocalTime inicio, fin;
    private final BigDecimal porcentaje;

    public ReglaHappyHour(LocalTime inicio, LocalTime fin, BigDecimal porcentaje) {
        this.inicio=inicio; this.fin=fin; this.porcentaje=porcentaje;
    }

    @Override
    public BigDecimal aplicar(BigDecimal precioActual, BigDecimal precioBase, int cantidad) {
        boolean activa = !LocalTime.now().isBefore(inicio) && !LocalTime.now().isAfter(fin);
        if (!activa) return precioActual.setScale(2, RoundingMode.HALF_UP);
        BigDecimal desc = precioActual.multiply(porcentaje);
        BigDecimal res = precioActual.subtract(desc);
        return (res.signum()<0 ? BigDecimal.ZERO : res.setScale(2, RoundingMode.HALF_UP));
    }

    @Override public String nombre(){ return "HappyHour("+inicio+"-"+fin+")"; }
}

