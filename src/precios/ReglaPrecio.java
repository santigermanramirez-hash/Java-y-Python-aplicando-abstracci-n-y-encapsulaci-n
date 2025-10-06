package precios;

import java.math.BigDecimal;

public interface ReglaPrecio {
    BigDecimal aplicar(BigDecimal precioActual, BigDecimal precioBase, int cantidad);
    String nombre();
}
