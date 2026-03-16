/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package totalcompra;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class TotalCompra {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
    double precio;
    int cantidad;
    System.out.println("Ingresa el precio: ");
    precio = sc.nextDouble();
    System.out.println("Ingresa la cantidad: ");
    cantidad = sc.nextInt();
    mostrarDetalle(precio, cantidad);
    double total = calcularTotal(precio, cantidad);
    System.out.println("Total: $" + total);
    estadoCompra(total);
  }
  static void mostrarDetalle(double p, int c) {
    System.out.println("Precio: $" + p);
    System.out.println("Cantidad: " + c);
  }
  static double calcularTotal(double precio, int cantidad) {
    return precio * cantidad;
  }
static void estadoCompra(double total) {
    if (total > 100)
      System.out.println("Compra grande");
    else
      System.out.println("Compra normal");
  }
}

   
    

