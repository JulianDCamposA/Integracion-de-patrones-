package decorator;

public class NotificacionBase implements Notificador {
    public void enviar(String mensaje) {
        System.out.println("Enviando: " + mensaje);
    }
}
