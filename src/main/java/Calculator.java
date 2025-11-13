import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.logging.Logger;

public class Calculator {
    public static void main(String[] args) {
        Logger logger = Logger.getLogger(Calculator.class.getName());
        Scanner input = new Scanner(System.in, StandardCharsets.UTF_8);
        logger.info("Enter the first number: ");
        double num1 = input.nextDouble();
        logger.info("Enter the second number: ");
        double num2 = input.nextDouble();

        double sum= addValues(num1, num2);
        logger.info(() -> String.format("the result is" + sum));
    }
    public static double addValues(double num1, double num2) {
        return num1 + num2;
    }
    public static double substractValues(double num1, double num2) {
        return num1 - num2;
    }
    public static double multiplyValues(double num1, double num2) {
        return num1 * num2;
    }
    public static double divideValues(double num1, double num2) {
        if (num2 == 0) {
            return 0;
        }
        return num1;
    }


}
