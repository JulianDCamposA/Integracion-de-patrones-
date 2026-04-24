package decorator;

public class LoggingDecorator extends DecoradorNotificacion {

    public LoggingDecorator(Notificador n) {
        super(n);
    }

    public void enviar(String mensaje) {
        System.out.println("LOG: enviando mensaje...");
        wrappee.enviar(mensaje);
    }
}
