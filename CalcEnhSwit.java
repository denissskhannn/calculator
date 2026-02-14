import java.util.Scanner;

public class CalcEnhSwit {
    public static void main(String[] args) {
    
        Scanner scanner = new Scanner(System.in);

        double num1;
        double num2;
        double result = 0;
        char operator;
        boolean validOperation = true;

        System.out.print("Enter the first number: ");
        num1 = scanner.nextDouble();
        System.out.print("Enter an operation: (+, -, *, /) ");
        operator = scanner.next().charAt(0);
        System.out.print("Enter the second number: ");
        num2 = scanner.nextDouble();

        if(num1 instanceof Double) {
            System.out.print("Horray");
        }

        switch(operator) {
            case '+' -> result = num1 + num2;
            case '-' -> result = num1 - num2;
            case '*' -> result = num1 * num2;
            case '/' -> {
                if(num2 == 0) {
                    System.out.print("You cannot divide by zero");
                    validOperation = false;
                }
                else {
                    result = num1 / num2;
                }
            }
            default -> {
                System.out.println("Wrong operator");
                validOperation = false;
            }
        }

        if(validOperation) {
            System.out.printf("%.2f", result);
        }

        scanner.close();
  }
}
