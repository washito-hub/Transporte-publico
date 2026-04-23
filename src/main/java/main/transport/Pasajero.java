/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.transport;

/**
 *
 * @author BRANDON
 */
public class Pasajero {

    String nombre;
    String destino;
    String folio;
    double precio;

    public Pasajero(String nombre, String destino) {
        this.nombre  = nombre;
        this.destino = destino;
        this.folio   = "";
        this.precio  = 0;
    }

    public String getNombre()  { return this.nombre;  }
    public String getDestino() { return this.destino; }
    public String getFolio()   { return this.folio;   }
    public double getPrecio()  { return this.precio;  }

    public void mostrarTicket() {
        System.out.println("+----------------------------------+");
        System.out.println("|    TICKET - AUTOTRANSPORTES     |");
        System.out.println("|            ITSMEÑOS             |");
        System.out.println("+----------------------------------+");
        System.out.println("| Folio   : " + folio);
        System.out.println("| Nombre  : " + nombre);
        System.out.println("| Destino : " + destino);
        System.out.println("| Precio  : $" + precio);
        System.out.println("+----------------------------------+");
    }
}