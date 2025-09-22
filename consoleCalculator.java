import java.util.Scanner;

public class ConsoleCalculator {

    public static void calculate(String s) {
        double result = 0;
        try {
            if (s.contains("+")) {
                String[] st = s.split("\\+");
                result = Double.parseDouble(st[0]) + Double.parseDouble(st[1]);
                System.out.println("Result: " + result);

            } else if (s.contains("-")) {
                String[] st = s.split("\\-");
                result = Double.parseDouble(st[0]) - Double.parseDouble(st[1]);
                System.out.println("Result: " + result);

            } else if (s.contains("*")) {
                String[] st = s.split("\\*");
                result = Double.parseDouble(st[0]) * Double.parseDouble(st[1]);
                System.out.println("Result: " + result);

            } else if (s.contains("/")) {
                String[] st = s.split("\\/");
                double divisor = Double.parseDouble(st[1]);
                if (divisor == 0) {
                    System.out.println("Error: Division by zero");
                    return;
                }
                result = Double.parseDouble(st[0]) / divisor;
                System.out.println("Result: " + result);

            } else if (s.contains("^")) {
                String[] st = s.split("\\^");
                result = Math.pow(Double.parseDouble(st[0]), Double.parseDouble(st[1]));
                System.out.println("Result: " + result);

            } else {
                System.out.println("Error: Invalid expression");
            }
        } catch (Exception e) {
            System.out.println("Error: Invalid input format");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter expression (e.g., 2+3, 4*5, 2^3) or type 'exit' to quit: ");
            String input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Calculator closed. Goodbye!");
                break;
            }

            calculate(input);
        }

        sc.close();
    }
}