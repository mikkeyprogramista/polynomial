package pl.gornik;

import java.util.Scanner;

public class Main2 {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Obliczanie wartości wielomianu metodą Hornera!");
        System.out.println("Podaj kolejno współczynniki wielomianu oddzielone spacjami");
        String factorsStr = SCANNER.nextLine();
        String[] parts = factorsStr.split(" ");
        double[] factors = new double[parts.length];

        for (int i = 0; i < factors.length; i++) {
            factors[i] = Double.parseDouble(parts[i]);
        }

        System.out.println("Podaj wartość x: ");
        double x = readDouble();

        System.out.println("Wartość wielomianu dla podanego x wynosi: " + getValue(factors, x));
    }

    private static double getValue(double[] factors, double x) {
        double result = factors[0];

        for (int i = 1; i < factors.length; i++) {
            result = result * x + factors[i];
        }

        return result;
    }

    private static double readDouble() {
        return Double.parseDouble(SCANNER.nextLine());
    }
}
