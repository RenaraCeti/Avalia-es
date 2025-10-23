import java.util.Scanner;

public class Avaliação2 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite a temperatura em Celsius (°C): ");

        double celsius = entrada.nextDouble();

        double fahrenheit = converterParaFahrenheit(celsius);

        double kelvin = converterParaKelvin(celsius);

        System.out.println("\n--- Resultados da Conversão ---");

        System.out.printf("Temperatura em Celsius: %.2f °C%n", celsius);

        System.out.printf("Temperatura em Fahrenheit: %.2f °F%n", fahrenheit);

        System.out.printf("Temperatura em Kelvin: %.2f K%n", kelvin);

        entrada.close();

    }

    public static double converterParaFahrenheit(double celsius) {

        return (celsius * 9 / 5) + 32;

    }

    public static double converterParaKelvin(double celsius) {

        return celsius + 273.15;

    }


}

