package tienda;

public class Electronico extends Producto {
    
    private String marca;
    private int mesesGarantia;

    public Electronico(String marca, int mesesGarantia, String id, String nombre, double precio) {
        super(id, nombre, precio);
        this.marca = marca;
        this.mesesGarantia = mesesGarantia;
    }
    
    @Override
    public void mostrarDatos() {
        System.out.println("Nombre : "+ nombre);
        System.out.println("Id : "+id);
        System.out.println("Precio : $"+precio);
        System.out.println("Garantia : "+mesesGarantia);
        System.out.println("Marca : "+marca+"\n");
    }
    

    public Electronico() {
    }
    
    public void extenderGarantia(int mesesExtendidos){
        mesesGarantia = mesesGarantia + mesesExtendidos;
    }

    @Override
    public double calcularEnvio() {
        double precioEnvio = precio * 0.09;
        return precioEnvio;     
    }   
}
