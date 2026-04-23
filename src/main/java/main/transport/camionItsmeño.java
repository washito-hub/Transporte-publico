/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.transport;

/**
 *
 * @author BRANDON
 */
public class camionItsmeño {

    int      numeroUnidad;
    int      capacidad;
    int      totalPasajeros;
    double   ingresosTotales;
    int      contadorFolio;
    int      pasajerosTehuantepec;
    int      pasajerosSalinaCruz;
    double   precioTehuantepec;
    double   precioSalinaCruz;
    Pasajero[] listaPasajeros;

    public camionItsmeño(int numeroUnidad, int capacidad) {
        this.numeroUnidad         = numeroUnidad;
        this.capacidad            = capacidad;
        this.totalPasajeros       = 0;
        this.ingresosTotales      = 0;
        this.contadorFolio        = 0;
        this.pasajerosTehuantepec = 0;
        this.pasajerosSalinaCruz  = 0;
        this.precioTehuantepec    = 0;
        this.precioSalinaCruz     = 0;
        this.listaPasajeros       = new Pasajero[capacidad];
    }

    public void abordar(Pasajero p) {

        if (totalPasajeros >= capacidad) {
            System.out.println("CAMION LLENO - No puede abordar: " + p.getNombre());
            return;
        }

        if (!p.getDestino().equalsIgnoreCase("Tehuantepec") &&
            !p.getDestino().equalsIgnoreCase("Salina Cruz")) {
            System.out.println("DESTINO INVALIDO para " + p.getNombre()
                             + " -> " + p.getDestino());
            return;
        }

        contadorFolio++;
        p.folio = "IST-" + numeroUnidad + "-" + String.format("%03d", contadorFolio);

        double precio = 0;
        if (p.getDestino().equalsIgnoreCase("Tehuantepec")) {
            precio = precioTehuantepec;
            pasajerosTehuantepec++;
        } else {
            precio = precioSalinaCruz;
            pasajerosSalinaCruz++;
        }

        if (precio < 10) {
            precio = 10;
        }

        p.precio                       = precio;
        listaPasajeros[totalPasajeros] = p;
        ingresosTotales               += precio;
        totalPasajeros++;

        System.out.println("Registrado -> Folio: " + p.getFolio()
                         + " | Nombre: " + p.getNombre()
                         + " | Destino: " + p.getDestino()
                         + " | Precio: $" + p.getPrecio());
    }

    public void abordar(String nombre, String destino) {
        Pasajero p = new Pasajero(nombre, destino);
        abordar(p);
    }

    public double calcularIngresos() {
        return ingresosTotales;
    }

    public double calcularIngresosTehuantepec() {
        return pasajerosTehuantepec * precioTehuantepec;
    }

    public double calcularIngresosSalinaCruz() {
        return pasajerosSalinaCruz * precioSalinaCruz;
    }

    public void mostrarListaPasajeros() {
        System.out.println("+------+----------------+-----------------+--------------+");
        System.out.println("| No.  | Folio          | Nombre          | Destino      |");
        System.out.println("+------+----------------+-----------------+--------------+");

        for (int i = 0; i < totalPasajeros; i++) {
            Pasajero p = listaPasajeros[i];
            System.out.printf("| %-4d | %-14s | %-15s | %-12s |%n",
                              (i + 1),
                              p.getFolio(),
                              p.getNombre(),
                              p.getDestino());
        }
        System.out.println("+------+----------------+-----------------+--------------+");
    }

    public void mostrarResumen() {
        System.out.println("+------------------------------------------------------+");
        System.out.println("|      RESUMEN DEL VIAJE - AUTOTRANSPORTES ITSMEÑOS   |");
        System.out.println("+------------------------------------------------------+");
        System.out.println("| Unidad   : " + numeroUnidad);
        System.out.println("| Ruta     : Juchitan -> Tehuantepec -> Salina Cruz");
        System.out.println("| Capacidad: " + capacidad + " pasajeros");
        System.out.println("+----------------------+-----------+--------+-----------+");
        System.out.println("| Destino              | Pasajeros | Precio | Subtotal  |");
        System.out.println("+----------------------+-----------+--------+-----------+");
        System.out.printf("| %-20s | %-9d | $%-6.1f | $%-8.1f |%n",
                          "Tehuantepec",
                          pasajerosTehuantepec,
                          precioTehuantepec,
                          calcularIngresosTehuantepec());
        System.out.printf("| %-20s | %-9d | $%-6.1f | $%-8.1f |%n",
                          "Salina Cruz",
                          pasajerosSalinaCruz,
                          precioSalinaCruz,
                          calcularIngresosSalinaCruz());
        System.out.println("+----------------------+-----------+--------+-----------+");
        System.out.println("| Total pasajeros : " + totalPasajeros + " / " + capacidad);
        System.out.println("| Lugares libres  : " + (capacidad - totalPasajeros));
        System.out.println("| TOTAL RECAUDADO : $" + ingresosTotales);
        System.out.println("+------------------------------------------------------+");
    }
}