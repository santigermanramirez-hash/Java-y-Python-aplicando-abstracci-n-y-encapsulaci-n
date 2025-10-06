package notificaciones;

import java.util.ArrayList;
import java.util.List;

public final class ServicioNotificaciones {
    private final List<Notificador> canales = new ArrayList<>();

    public void agregar(Notificador n){ if (n!=null) canales.add(n); }

    public void notificarATodos(String destinatario, String mensaje){
        for (Notificador n: canales){
            try { n.enviar(destinatario, mensaje); }
            catch (Exception e){
                System.out.println("Canal " + n.nombre() + " falló: " + e.getMessage());
                // seguimos con los demás (servicio activo)
            }
        }
    }

    public List<Notificador> verCanales(){ return List.copyOf(canales); }
}
