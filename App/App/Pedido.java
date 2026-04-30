/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

/**
 *
 * @author diego
 */
class Pedido {
    private Cliente cliente;
    private Escultor escultor;
    private Escultura escultura;
    private int cantidad;
    private String fecha;

    public Pedido() {
    }
    
    

    public Pedido(Cliente cliente, Escultor escultor, Escultura escultura, int cantidad, String fecha) {
        this.cliente = cliente;
        this.escultor = escultor;
        this.escultura = escultura;
        this.cantidad = cantidad;
        this.fecha = fecha;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Escultor getEscultor() {
        return escultor;
    }

    public void setEscultor(Escultor escultor) {
        this.escultor = escultor;
    }

    public Escultura getEscultura() {
        return escultura;
    }

    public void setEscultura(Escultura escultura) {
        this.escultura = escultura;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    
    public double calcularTotalBruto() {
        return cantidad * escultura.getPrecioUnitario();
    }

    public double calcularDescuento() {
        double bruto = calcularTotalBruto();
        double descuento = 0;

        if (cliente.getEdad() > 80) {
            double d1 = bruto * 0.10;
            double restante = bruto - d1;
            double d2 = restante * 0.20;
            descuento = d1 + d2;
        } else if (cliente.getEdad() > 65) {
            descuento = bruto * 0.10;
        } else if (bruto > 1_000_000) {
            descuento = bruto * 0.10;
        }

        return descuento;
    }

    public double calcularTotalNeto() {
        return calcularTotalBruto() - calcularDescuento();
    }

    }
