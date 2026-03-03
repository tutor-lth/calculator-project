import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Java 계산기 ===");
        while(true)
        {
            double result = 0.0;

            System.out.print("첫 번째 숫자를 입력하세요: ");
            double firstNum = scanner.nextDouble();

            System.out.print("연산자를 입력하세요 (+, -, *, /): ");
            String operator = scanner.next();

            System.out.print("두 번째 숫자를 입력하세요: ");
            double secondNum = scanner.nextDouble();

            break;
        }
        System.out.println("계산기를 종료합니다.");
        scanner.close();
    }

}