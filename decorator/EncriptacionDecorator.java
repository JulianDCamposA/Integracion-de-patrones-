package decorator;

public class EncriptacionDecorator extends DecoradorNotificacion {

    public EncriptacionDecorator(Notificador n) {
        super(n);
    }

    public void enviar(String mensaje) {
        mensaje = "[CIFRADO]" + mensaje;
        wrappee.enviar(mensaje);
    }
}
