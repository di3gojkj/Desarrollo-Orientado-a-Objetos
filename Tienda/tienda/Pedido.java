package tienda;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    public List<Producto> listaProductos; // público para acceder desde Tienda
    private double total;

    public Pedido() {
        listaProductos = new ArrayList<>();
        total = 0;
    }

    public void agregarProducto(Producto producto) {
        listaProductos.add(producto);
        total += producto.getPrecio();
    }

    public double calcularTotal() {
        return total;
    }

    public double calcularTotalConEnvio() {
        double totalConEnvio = total;
        for (Producto p : listaProductos) {
            totalConEnvio += p.calcularEnvio();
        }
        return totalConEnvio;
    }

    public List<Producto> getListaProductos() {
        return listaProductos;
    }
}
