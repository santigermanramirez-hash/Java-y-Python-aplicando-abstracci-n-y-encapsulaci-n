package precios;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ReglaDescuentoPorcentaje implements ReglaPrecio {
    private final BigDecimal porcentaje; // 0.10 = 10%

    public ReglaDescuentoPorcentaje(BigDecimal porcentaje) {
        if (porcentaje == null || porcentaje.signum() < 0) throw new IllegalArgumentException("Porcentaje inválido.");
        this.porcentaje = porcentaje;
    }

    @Override
    public BigDecimal aplicar(BigDecimal precioActual, BigDecimal precioBase, int cantidad) {
        BigDecimal desc = precioActual.multiply(porcentaje);
        BigDecimal res = precioActual.subtract(desc);
        return (res.signum()<0 ? BigDecimal.ZERO : res.setScale(2, RoundingMode.HALF_UP));
    }
    @Override public String nombre(){ return "Descuento %"+ porcentaje.multiply(BigDecimal.valueOf(100)).intValue(); }
}
