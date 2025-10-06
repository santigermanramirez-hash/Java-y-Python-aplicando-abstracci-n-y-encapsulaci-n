package precios;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ReglaDosPorUno implements ReglaPrecio {
    @Override
    public BigDecimal aplicar(BigDecimal precioActual, BigDecimal precioBase, int cantidad) {
        int pagas = (cantidad/2) + (cantidad%2);
        BigDecimal promo = precioBase.multiply(BigDecimal.valueOf(pagas)).setScale(2, RoundingMode.HALF_UP);
        return precioActual.min(promo).setScale(2, RoundingMode.HALF_UP);
    }
    @Override public String nombre(){ return "2x1"; }
}

