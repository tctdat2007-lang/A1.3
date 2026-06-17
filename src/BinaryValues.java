import java.util.Scanner;

public class BinaryValues {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Give a binary number:");
        String binary = scanner.nextLine();

        int decimal = 0;

        for (int i = 0; i < binary.length(); i++) {
            char bit = binary.charAt(i);

            decimal = decimal * 2;

            if (bit == '1') {
                decimal = decimal + 1;
            }
        }

        System.out.println("The decimal value is " + decimal);
    }
}