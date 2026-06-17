import java.util.Scanner;

public class PrimeNumberGenerator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Give start:");
        int start = Integer.parseInt(scanner.nextLine());

        System.out.println("Give end:");
        int end = Integer.parseInt(scanner.nextLine());

        for (int number = start; number <= end; number++) {
            boolean isPrime = true;

            if (number <= 1) {
                isPrime = false;
            }

            for (int divisor = 2; divisor < number; divisor++) {
                if (number % divisor == 0) {
                    isPrime = false;
                }
            }

            if (isPrime) {
                System.out.println(number);
            }
        }
    }
}