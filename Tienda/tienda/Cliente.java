package tienda;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nombre;
    private String id;
    private List<Pedido> pedidos;

    public Cliente(String nombre, String id) {
        this.nombre = nombre;
        this.id = id;
        this.pedidos = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarPedido(Pedido pedido) {
        pedidos.add(pedido);
    }
}
