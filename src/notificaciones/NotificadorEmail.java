package notificaciones;

public class NotificadorEmail implements Notificador {
    private final String usuarioSmtp;
    private final String claveSmtp;

    public NotificadorEmail(String usuario, String clave) { this.usuarioSmtp=usuario; this.claveSmtp=clave; }

    @Override public String nombre(){ return "Email"; }

    @Override public void enviar(String dest, String msg) throws Exception {
        if (usuarioSmtp==null||usuarioSmtp.isBlank()||claveSmtp==null||claveSmtp.isBlank())
            throw new Exception("Email: credenciales faltantes.");
        if (dest==null||dest.isBlank()) throw new Exception("Email: destinatario vacío.");
        if (msg==null||msg.length()>200) throw new Exception("Email: mensaje muy grande.");
        System.out.println("[Email] Enviado a " + dest + ": " + msg);
    }
}
