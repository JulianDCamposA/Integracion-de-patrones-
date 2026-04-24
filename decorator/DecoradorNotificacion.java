package decorator;

public abstract class DecoradorNotificacion implements Notificador {
    protected Notificador wrappee;

    public DecoradorNotificacion(Notificador n) {
        this.wrappee = n;
    }
}
