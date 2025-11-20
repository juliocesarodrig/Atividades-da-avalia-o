import java.util.Scanner;

public class Atividade02 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=====================================================");
        System.out.println("ATIVIDADE 02: Conversão de Temperatura");
        System.out.println("=====================================================");

        System.out.print("Por favor, insira a temperatura em graus Celsius (°C): ");
        double celsius;
        
        while (!scanner.hasNextDouble()) {
            System.out.println("Entrada inválida. Por favor, insira um número.");
            scanner.next();
            System.out.print("Por favor, insira a temperatura em graus Celsius (°C): ");
        }
        celsius = scanner.nextDouble();

        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;
        double kelvin = celsius + 273.15;

        System.out.println("\n--- Resultados da Atividade 02 ---");
        System.out.printf("Temperatura em Celsius: %.2f °C\n", celsius);
        System.out.printf("Temperatura em Fahrenheit: %.2f °F\n", fahrenheit);
        System.out.printf("Temperatura em Kelvin: %.2f K\n", kelvin);
        System.out.println("=====================================================");

        scanner.close();
    }
}
