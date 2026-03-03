import java.util.InputMismatchException; // 추가됨
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Java 계산기 ===");

        while (true) {
            try { // 에러 방어막 시작
                System.out.print("\n첫 번째 숫자를 입력하세요: ");
                double num1 = scanner.nextDouble();

                System.out.print("연산자를 입력하세요 (+, -, *, /): ");
                String operator = scanner.next();

                System.out.print("두 번째 숫자를 입력하세요: ");
                double num2 = scanner.nextDouble();

                double result = 0;
                boolean validOperation = true;

                if (operator.equals("+")) {
                    result = num1 + num2;
                } else if (operator.equals("-")) {
                    result = num1 - num2;
                } else if (operator.equals("*")) {
                    result = num1 * num2;
                } else if (operator.equals("/")) {
                    // 0으로 나누기 방어 로직 추가
                    if (num2 == 0) {
                        System.out.println("⚠️ 오류: 0으로 나눌 수 없습니다.");
                        validOperation = false;
                    } else {
                        result = num1 / num2;
                    }
                } else {
                    // 잘못된 연산자 방어 로직 추가
                    System.out.println("⚠️ 오류: 지원하지 않는 연산자입니다.");
                    validOperation = false;
                }

                if (validOperation) {
                    System.out.println("결과: " + num1 + " " + operator + " " + num2 + " = " + result);
                }

                System.out.print("계속 계산하시겠습니까? (y/n): ");
                String choice = scanner.next();
                if (choice.equalsIgnoreCase("n")) {
                    break;
                }

                // 문자를 입력했을 때의 방어 로직 추가
            } catch (InputMismatchException e) {
                System.out.println("⚠️ 오류: 숫자를 입력해주세요.");
                scanner.nextLine();
            }
        }

        System.out.println("계산기를 종료합니다.");
        scanner.close();
    }
}