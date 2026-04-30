/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package app;

import java.util.Scanner;

/**
 *
 * @author diego
 */
public class App {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        Cliente clientes = new Cliente();
        Escultor escultores = new Escultor();
        Escultura esculturas = new Escultura();
        Pedido pedidos = new Pedido();
        Galeria galeria = new Galeria();
        int opcion;
        
        do{
            System.out.println("Sisitema de pedidos de esculturas artisticas");
            System.out.println("1. Ingresar Cliente");
            System.out.println("2. Ingresar escultor");
            System.out.println("3. Ingresar Escultura");
            System.out.println("4. Generar pedido");
            System.out.println("5. Salir");
            opcion = input.nextInt();
            
            if (opcion == 1){
            
                System.out.println("Rut: ");
                String rut = input.next();
                
                System.out.println("Nombre: ");
                String nombre = input.next();
                
                System.out.println("Edad: ");
                int edad = input.nextInt();
                
                clientes.setRut(rut);
                clientes.setNombre(nombre);
                clientes.setEdad(edad);
                System.out.println("cliente ingresado"); 
                
                
            }else if(opcion == 2){
                System.out.println("Rut: ");
                String rute = input.next();
                
                System.out.println("Numero escultor: ");
                int numero = input.nextInt();
                
                System.out.println("nombre");
                String nombree = input.next();
                
                
                System.out.println("Fecha de ingreso: ");
                String fecha = input.next();
                
                System.out.println("ID Galeria: ");
                int gid = input.nextInt();
                
                System.out.println("nombre galeria: ");
                String gnom = input.next();
                
                System.out.println("comuna galeria");
                String comuna = input.next();
                
                galeria.setId(gid);
                galeria.setNombre(nombree);
                galeria.setComuna(comuna);
                System.out.println("Galeria Ingresada");
                
                escultores.setRut(rute);
                escultores.setNumero(numero);
                escultores.setNombre(nombree);
                escultores.setFechaIngreso(fecha);
                escultores.setGaleria(galeria);
                System.out.println("Escultor ingresado");
            }else if(opcion == 3){
                System.out.println("Codigo Escultura: ");
                String cod = input.next();
                
                System.out.println("Nombre Escultura: ");
                String nc = input.next();
                
                System.out.println("Material (marmol, madera, bronce): ");
                String mat = input.next();
                
                System.out.println("Tipo: ");
                String tipo = input.next();
                
                
                esculturas.setCodigoCultura(cod);
                esculturas.setNombreCultura(nc);
                esculturas.setMaterial(mat);
                esculturas.setTipo(tipo);
                System.out.println("Escultura ingresada");
                
            }else if(opcion == 4){
                System.out.println("Rut Cliente: ");
                String rutc = input.next();
                
                System.out.println("Codigo Escultura: ");
                String code = input.next();
                
                System.out.println("Rut Escultor: ");
                String rute = input.next();
                
                System.out.println("Cantidad");
                int cant = input.nextInt();
                
                pedidos.setCliente(clientes);
                pedidos.setCantidad(cant);
                pedidos.setEscultor(escultores);
                pedidos.setEscultura(esculturas);
                pedidos.setFecha(rute);
                pedidos.calcularTotalBruto();
                pedidos.calcularTotalNeto();
                pedidos.calcularDescuento();
                System.out.println("pedido generado");
                        
                       
            }else if(opcion == 5){
                System.out.println("saliendo del sistema...");
            }
        }while (opcion != 6);
        
        }
}