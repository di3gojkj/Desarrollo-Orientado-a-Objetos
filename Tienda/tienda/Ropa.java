package tienda;

public class Ropa extends Producto{
    
    private String talla;
    private String color;

    public Ropa(String talla, String color, String id, String nombre, double precio) {
        super(id, nombre, precio);
        this.talla = talla;
        this.color = color;
    }
     
    @Override
    public double calcularEnvio(){
        return 1500;
    }


    public void ajustarTalla(String talla) {
        this.talla = talla;
    }

    public Ropa() {
    }

    @Override
    public void mostrarDatos() {
        System.out.println("Nombre : "+ nombre);
        System.out.println("Id : "+id);
        System.out.println("Precio : $"+precio);
        System.out.println("Color : "+color);
        System.out.println("Talla : "+talla+"\n");
    }
}
