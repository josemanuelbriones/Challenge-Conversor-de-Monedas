package Controller;

import Model.ServicioCambio;
import View.VistaConsola;

public class ControladorConversor {
    private final VistaConsola vista;
    private final ServicioCambio servicio;

    public ControladorConversor() {
        this.vista = new VistaConsola();
        this.servicio = new ServicioCambio();
    }

    public void iniciar() {
        int opcion = 0;

        while (opcion != 7) {
            vista.mostrarMenu();
            opcion = vista.leerOpcion();

            if (opcion >= 1 && opcion <= 6) {
                double cantidad = vista.leerCantidad();
                procesarConversion(opcion, cantidad);
            } else if (opcion == 7) {
                vista.mostrarMensajeDespedida();
            } else {
                vista.mostrarErrorOpcion();
            }
        }
    }

    private void procesarConversion(int opcion, double cantidad) {
        String monedaBase = "";
        String monedaDestino = "";

        switch (opcion) {
            case 1 -> { monedaBase = "USD"; monedaDestino = "ARS"; }
            case 2 -> { monedaBase = "ARS"; monedaDestino = "USD"; }
            case 3 -> { monedaBase = "USD"; monedaDestino = "BRL"; }
            case 4 -> { monedaBase = "BRL"; monedaDestino = "USD"; }
            case 5 -> { monedaBase = "USD"; monedaDestino = "COP"; }
            case 6 -> { monedaBase = "COP"; monedaDestino = "USD"; }
        }

        double tasa = servicio.obtenerTasaDeCambio(monedaBase, monedaDestino);

        if (tasa > 0) {
            double resultado = cantidad * tasa;
            vista.mostrarResultado(cantidad, monedaBase, resultado, monedaDestino);
        }
    }
}