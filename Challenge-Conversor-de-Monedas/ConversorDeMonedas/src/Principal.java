import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        double cantidad;

        do {
            System.out.println("Bienvenido al conversor de monedas\n");
            System.out.println("1 - Dólar a Peso Argentino");
            System.out.println("2 - Peso Argentino a Dólar");
            System.out.println("3 - Dólar a Real Brasileño");
            System.out.println("4 - Real Brasileño a Dólar");
            System.out.println("5 - Dólar a Peso Colombiano");
            System.out.println("6 - Peso Colombiano a Dólar");
            System.out.println("7 - Salir");
            System.out.println("Elija una opción\n**************************\n");
            opcion = scanner.nextInt();

            String monedaNacional = "";
            String monedaExtranjera = "";

            switch (opcion) {
                case 1:
                    monedaNacional = "USD";
                    monedaExtranjera = "ARS";
                    break;
                case 2:
                    monedaNacional = "ARS";
                    monedaExtranjera = "USD";
                    break;
                case 3:
                    monedaNacional = "USD";
                    monedaExtranjera = "BRL";
                    break;
                case 4:
                    monedaNacional = "BRL";
                    monedaExtranjera = "USD";
                    break;
                case 5:
                    monedaNacional = "USD";
                    monedaExtranjera = "COP";
                    break;
                case 6:
                    monedaNacional = "COP";
                    monedaExtranjera = "USD";
                    break;
                case 7:
                    System.out.println("Gracias por usar el conversor de monedas");
                    break;
                default:
                    System.out.println("Opción no valida");
                    continue;
            }
            if (opcion >= 1 && opcion <= 6) {
                System.out.println("Ingrese la cantidad que desea convertir: ");
                cantidad = scanner.nextDouble();
                double resultado = Moneda.conversor(monedaNacional, monedaExtranjera, cantidad);
                System.out.printf("El valor " + cantidad + " corresponde al valor final de %.2f %s\n\n", resultado, monedaExtranjera);
                System.out.println("====================================");
            }
        } while (opcion != 7);
        scanner.close();
    }
}
