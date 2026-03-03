import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Java 계산기 ===");

        while (true) {
            System.out.print("\n첫 번째 숫자를 입력하세요: ");
            double num1 = scanner.nextDouble();

            System.out.print("연산자를 입력하세요 (+, -, *, /): ");
            String operator = scanner.next();

            System.out.print("두 번째 숫자를 입력하세요: ");
            double num2 = scanner.nextDouble();

            double result = 0;

            // 사칙연산 로직
            if (operator.equals("+")) {
                result = num1 + num2;
            } else if (operator.equals("-")) {
                result = num1 - num2;
            } else if (operator.equals("*")) {
                result = num1 * num2;
            } else if (operator.equals("/")) {
                result = num1 / num2;
            }

            // 결과 출력
            System.out.println("결과: " + num1 + " " + operator + " " + num2 + " = " + result);

            System.out.print("계속 계산하시겠습니까? (y/n): ");
            String choice = scanner.next();
            if (choice.equalsIgnoreCase("n")) {
                break;
            }
        }

        System.out.println("계산기를 종료합니다.");
        scanner.close();
    }
}