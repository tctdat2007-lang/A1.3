import java.util.Scanner;

public class MultiplicationTableExam {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int points = 0;

        while (points < 10) {
            points = 0;

            for (int i = 1; i <= 10; i++) {
                int first = (int) (Math.random() * 10) + 1;
                int second = (int) (Math.random() * 10) + 1;

                System.out.println(first + " * " + second + " =");
                int answer = Integer.parseInt(scanner.nextLine());

                if (answer == first * second) {
                    System.out.println("Correct!");
                    points = points + 1;
                } else {
                    System.out.println("Incorrect.");
                }
            }

            if (points == 10) {
                System.out.println("Congratulations! You have mastered the multiplication tables.");
            } else {
                System.out.println("You got " + points + " points. Let's try again.");
            }
        }
    }
}