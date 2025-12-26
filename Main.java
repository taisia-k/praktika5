import java.util.Locale;
import java.util.Scanner;

public class Main {

    static double f(double x) {
        return x * x * x + x + 1;
    }

    static double trapezoid(double a, double b, int n) {
        double h = (b - a) / n;
        double sum = 0.5 * (f(a) + f(b));
        for (int i = 1; i < n; i++) {
            sum += f(a + i * h);
        }
        return sum * h;
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите a: ");
        double a = sc.nextDouble();

        System.out.print("Введите b: ");
        double b = sc.nextDouble();

        if (a > b) {
            double t = a;
            a = b;
            b = t;
        }

        int n = 100000;
        double area = trapezoid(a, b, n);

        System.out.printf("Площадь под графиком на [%.6f, %.6f] ≈ %.6f%n", a, b, area);
    }
}
