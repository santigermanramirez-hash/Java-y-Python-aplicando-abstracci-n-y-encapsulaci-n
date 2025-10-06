package precios;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public final class MotorPrecios {
    private final List<ReglaPrecio> reglas = new ArrayList<>();

    public void agregar(ReglaPrecio r){ if (r!=null) reglas.add(r); }

    public BigDecimal calcular(BigDecimal precioBase, int cantidad){
        if (precioBase==null || precioBase.signum()<0) throw new IllegalArgumentException("Precio base inválido.");
        if (cantidad<=0) throw new IllegalArgumentException("Cantidad inválida.");

        BigDecimal precio = precioBase.multiply(BigDecimal.valueOf(cantidad));
        for (ReglaPrecio r: reglas) precio = r.aplicar(precio, precioBase, cantidad);
        return (precio.signum()<0 ? BigDecimal.ZERO : precio.setScale(2, RoundingMode.HALF_UP));
    }

    public List<ReglaPrecio> verReglas(){ return List.copyOf(reglas); }
}
