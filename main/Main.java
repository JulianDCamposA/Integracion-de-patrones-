package main;

import factory.PedidoFactory;
import model.Pedido;
import observer.*;
import strategy.*;
import decorator.*;

public class Main {
    public static void main(String[] args) {

        Pedido pedido = PedidoFactory.crearPedido("nacional", 2);

        pedido.agregarObservador(new Cliente());
        pedido.agregarObservador(new Logistica());

        pedido.setEstado("EN PREPARACION");
        pedido.setEstado("ENVIADO");

        System.out.println("Costo actual: " + pedido.calcularEnvio());
        pedido.setEstrategia(new EnvioExpress());
        System.out.println("Costo nuevo: " + pedido.calcularEnvio());

        Notificador noti = new LoggingDecorator(
                                new EncriptacionDecorator(
                                    new NotificacionBase()));

        noti.enviar("Pedido enviado");
    }
}
