package notificaciones;

public interface Notificador {
    String nombre();
    void enviar(String destinatario, String mensaje) throws Exception;
}
