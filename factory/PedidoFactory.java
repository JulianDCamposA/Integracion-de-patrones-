package factory;

import model.Pedido;
import strategy.*;

public class PedidoFactory {

    public static Pedido crearPedido(String tipo, double peso) {
        if (tipo.equalsIgnoreCase("nacional")) {
            return new Pedido(peso, new EnvioEstandar());
        } else if (tipo.equalsIgnoreCase("internacional")) {
            return new Pedido(peso, new EnvioExpress());
        }
        return null;
    }
}
