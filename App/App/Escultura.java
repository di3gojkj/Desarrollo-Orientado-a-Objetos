/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

/**
 *
 * @author diego
 */
public class Escultura {
    private String codigoCultura;
    private String nombreCultura;
    private String material;
    private String tipo;
    private int precioUnitario;

    public Escultura() {
    }

    public Escultura(String codigoCultura, String nombreCultura, String material, String tipo, int precioUnitario) {
        this.codigoCultura = codigoCultura;
        this.nombreCultura = nombreCultura;
        this.material = material;
        this.tipo = tipo;
        this.precioUnitario = precioUnitario;
        if (tipo == "figurativa" && material == "marmol") {
            precioUnitario = 150000;
        }
        if (tipo == "figurativa" && material == "madera") {
            precioUnitario = 120000;
        }
        if (tipo == "figurativa" && material == "bronce") {
            precioUnitario = 100000;
        }

        if (tipo == "abstracta" && material == "marmol") {
            precioUnitario = 130000;
        }
        if (tipo == "abstracta" && material == "madera") {
            precioUnitario = 100000;
        }
        if (tipo == "abstracta" && material == "bronce") {
            precioUnitario = 85000;
        }

        if (tipo == "conceptual" && material == "marmol") {
            precioUnitario = 110000;
        }
        if (tipo == "conceptual" && material == "madera") {
            precioUnitario = 90000;
        }
        if (tipo == "conceptual" && material == "bronce") {
            precioUnitario = 75000;
        }
    }

    public String getCodigoCultura() {
        return codigoCultura;
    }

    public void setCodigoCultura(String codigoCultura) {
        this.codigoCultura = codigoCultura;
    }

    public String getNombreCultura() {
        return nombreCultura;
    }

    public void setNombreCultura(String nombreCultura) {
        this.nombreCultura = nombreCultura;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(int precioUnitario) {
        this.precioUnitario = precioUnitario;
    }
} 

        
