package pl.gornik;

import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Podaj współczynniki trójmianu kwadratowego!");
        System.out.println("a: ");
        double a = readDouble();
        System.out.println("b: ");
        double b = readDouble();
        System.out.println("c: ");
        double c = readDouble();

        Roots roots;
        if (a == 0 && b == 0 && c == 0) System.out.println("Równanie tożsamościowe, x ∈ R");
        else if (a == 0 && b != 0) {
            double x = -b / c;
            System.out.println("Równanie ma pierwiastek x ∈ {" + x + "}");
        } else {
            roots = getRoots(a, b, c);

            if (roots == null) {
                System.out.println("Równanie sprzeczne, x ∈ ∅");
            } else if (roots.x1 == roots.x2) {
                System.out.println("Pierwiastek krotności 2, x ∈ {" + roots.x1 + "}");
            } else if (roots.x1 != roots.x2) {
                System.out.println("Istnieją 2 pierwiastki, x ∈ {" + roots.x1 + ", " + roots.x2 + "}");
            }
        }
    }

    private static Roots getRoots(
            double a,
            double b,
            double c) {
        Roots roots;
        double discriminant = Math.pow(b, 2) - 4 * a * c;
        double x2;
        double x1;

        if (discriminant == 0) {
            x1 = (-b) / (2 * a);
            roots = new Roots(x1, x1);
        } else if (discriminant > 0) {
            if (b < 0) {
                x1 = ((-b) + Math.sqrt(discriminant)) / (2 * a);
            } else {
                x1 = ((-b) - Math.sqrt(discriminant)) / (2 * a);
            }

            x2 = c / (a * x1);
            roots = new Roots(x1, x2);
        } else {
            roots = null;
        }

        return roots;
    }

    private static double readDouble() {
        return Double.parseDouble(SCANNER.nextLine());
    }
}
