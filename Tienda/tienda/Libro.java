package tienda;
public class Libro extends Producto {
    private int isbn;
    private String autor;
    private int cantPaginas;
    public Libro(int isbn, String autor, int cantPaginas, String id, String nombre, double precio) {
        super(id, nombre, precio);
        this.isbn = isbn;
        this.autor = autor;
        this.cantPaginas = cantPaginas;
    }
    public Libro() {
    }  
    public boolean esLecturaLiviana(){
    
        return cantPaginas < 300;
    }
    @Override
    public void mostrarDatos() {
        System.out.println("Nombre : "+ nombre);
        System.out.println("Id : "+id);
        System.out.println("Precio : $"+precio);
        System.out.println("ISBN : "+isbn);
        System.out.println("Cantidad de paginas : "+cantPaginas);
        System.out.println("Autor : "+autor+"\n");
    }
    @Override
    public double calcularEnvio(){
    
        if( esLecturaLiviana() ){
            return precio * 0.04;
        }else{
            return precio * 0.08;
        }
    }
    public int getIsbn() {
        return isbn;
    }
    public void setIsbn(int isbn) {
        this.isbn = isbn;
    }
    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }
    public int getCantPaginas() {
        return cantPaginas;
    }
    public void setCantPaginas(int cantPaginas) {
        this.cantPaginas = cantPaginas;
    }
    
    
}
