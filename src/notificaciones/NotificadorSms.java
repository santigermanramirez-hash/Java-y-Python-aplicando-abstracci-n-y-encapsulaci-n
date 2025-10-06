package notificaciones;

public class NotificadorSms implements Notificador {
    private final String token;
    public NotificadorSms(String token){ this.token=token; }

    @Override public String nombre(){ return "SMS"; }

    @Override public void enviar(String dest, String msg) throws Exception {
        if (token==null||token.isBlank()) throw new Exception("SMS: sin token.");
        if (dest==null||dest.isBlank()) throw new Exception("SMS: destinatario vacío.");
        if (msg==null||msg.length()>160) throw new Exception("SMS: mensaje muy grande (>160).");
        System.out.println("[SMS] Enviado a " + dest + ": " + msg);
    }
}
