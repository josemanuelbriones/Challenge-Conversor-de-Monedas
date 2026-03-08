package View;

import java.util.Scanner;

public class VistaConsola {
    private final Scanner scanner;

    public VistaConsola() {
        this.scanner = new Scanner(System.in);
    }

    public void mostrarMenu() {
        String menu = """
                ***************************************************
                Sea bienvenido/a al Conversor de Moneda =]
                
                1) Dólar =>> Peso argentino
                2) Peso argentino =>> Dólar
                3) Dólar =>> Real brasileño
                4) Real brasileño =>> Dólar
                5) Dólar =>> Peso colombiano
                6) Peso colombiano =>> Dólar
                7) Salir
                Elija una opción válida:
                ***************************************************
                """;
        System.out.println(menu);
    }

    public int leerOpcion() {
        return scanner.nextInt();
    }

    public double leerCantidad() {
        System.out.print("Ingrese el valor que desea convertir: ");
        return scanner.nextDouble();
    }

    public void mostrarResultado(double cantidad, String monedaOrigen, double resultado, String monedaDestino) {
        System.out.printf("El valor %.2f [%s] corresponde al valor final de =>> %.2f [%s]%n",
                cantidad, monedaOrigen, resultado, monedaDestino);
        System.out.println("---------------------------------------------------");
    }

    public void mostrarMensajeDespedida() {
        System.out.println("Finalizando el programa. ¡Gracias por usar el conversor!");
    }

    public void mostrarErrorOpcion() {
        System.out.println("Opción no válida. Por favor, intente de nuevo.");
    }
}
