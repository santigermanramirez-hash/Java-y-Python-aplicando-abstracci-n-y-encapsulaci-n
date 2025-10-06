package notificaciones;

public class NotificadorPush implements Notificador {
    private final String appKey;
    public NotificadorPush(String appKey){ this.appKey=appKey; }

    @Override public String nombre(){ return "Push"; }

    @Override public void enviar(String dest, String msg) throws Exception {
        if (appKey==null||appKey.isBlank()) throw new Exception("Push: sin appKey.");
        if (dest==null||dest.isBlank()) throw new Exception("Push: destinatario vacío.");
        if (msg==null||msg.isBlank()) throw new Exception("Push: mensaje vacío.");
        System.out.println("[Push] Enviado a " + dest + ": " + msg);
    }
}
