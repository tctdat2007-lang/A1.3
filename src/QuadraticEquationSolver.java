import java.util.Scanner;

public class QuadraticEquationSolver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Give coefficient a:");
        double a = Double.parseDouble(scanner.nextLine());

        System.out.println("Give coefficient b:");
        double b = Double.parseDouble(scanner.nextLine());

        System.out.println("Give coefficient c:");
        double c = Double.parseDouble(scanner.nextLine());

        double discriminant = b * b - 4 * a * c;

        if (discriminant < 0) {
            System.out.println("No real roots");
        } else {
            double firstRoot = (-b + Math.sqrt(discriminant)) / (2 * a);
            double secondRoot = (-b - Math.sqrt(discriminant)) / (2 * a);

            System.out.println("The roots are " + firstRoot + " and " + secondRoot);
        }
    }
}