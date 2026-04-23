/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package main.transport;

public class Transport {

    public static void main(String[] args) {

        camionItsmeño camion = new camionItsmeño(101, 10);

        camion.precioTehuantepec = 50;
        camion.precioSalinaCruz  = 80;

        System.out.println("+------------------------------------------------------+");
        System.out.println("|           AUTOTRANSPORTES ITSMEÑOS                  |");
        System.out.println("|   Juchitan -> Tehuantepec -> Salina Cruz            |");
        System.out.println("+------------------------------------------------------+");
        System.out.println();

        camion.abordar("Ana",    "Tehuantepec");
        camion.abordar("Luis",   "Tehuantepec");
        camion.abordar("Carlos", "Tehuantepec");
        camion.abordar("Marta",  "Tehuantepec");
        camion.abordar("Pedro",  "Tehuantepec");
        camion.abordar("Sofia",  "Salina Cruz");
        camion.abordar("Juan",   "Salina Cruz");
        camion.abordar("Elena",  "Salina Cruz");
        camion.abordar("Diego",  "Salina Cruz");
        camion.abordar("Laura",  "Salina Cruz");

        camion.mostrarListaPasajeros();
        camion.mostrarResumen();

        System.out.println("Total recaudado: $" + camion.calcularIngresos());

        System.out.println();
        System.out.println("PRUEBAS DE VALIDACION:");
        System.out.println();

        camion.abordar("Roberto", "Salina Cruz");
        camion.abordar("Maria",   "Oaxaca");
        camion.abordar("Jose",    "CDMX");

        System.out.println();
        System.out.println("TICKET INDIVIDUAL:");
        System.out.println();

        Pasajero vip = new Pasajero("Fernando", "Salina Cruz");
        camion.abordar(vip);
    }
}