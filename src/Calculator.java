import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Java 계산기 ===");

        double num1 = 0;
        boolean usePrevious = false; // 이전 결과 사용 여부 스위치 추가

        while (true) {
            try {
                // 이전 결과 사용 여부에 따라 질문을 다르게 함
                if (!usePrevious) {
                    System.out.print("\n첫 번째 숫자를 입력하세요: ");
                    num1 = scanner.nextDouble();
                    System.out.print("연산자를 입력하세요 (+, -, *, /): ");
                } else {
                    System.out.print("연산자 (+, -, *, /): ");
                }

                String operator = scanner.next();

                if (!usePrevious) {
                    System.out.print("두 번째 숫자를 입력하세요: ");
                } else {
                    System.out.print("숫자: ");
                }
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
                    if (num2 == 0) {
                        System.out.println("오류: 0으로 나눌 수 없습니다.");
                        validOperation = false;
                    } else {
                        result = num1 / num2;
                    }
                } else {
                    System.out.println("오류: 지원하지 않는 연산자입니다.");
                    validOperation = false;
                }

                // 결과 출력 및 이전 결과 사용 여부 묻기
                if (validOperation) {
                    if (!usePrevious) {
                        System.out.println("결과: " + num1 + " " + operator + " " + num2 + " = " + result);
                    } else {
                        System.out.println("결과: " + result);
                    }

                    System.out.print("\n이전 결과(" + result + ")를 사용하시겠습니까? (y/n, 종료는 exit): ");
                    String choice = scanner.next();

                    if (choice.equalsIgnoreCase("exit")) {
                        break;
                    } else if (choice.equalsIgnoreCase("y")) {
                        num1 = result;
                        usePrevious = true;
                    } else {
                        usePrevious = false;
                    }
                }

            } catch (InputMismatchException e) {
                System.out.println("오류: 숫자를 입력해주세요.");
                scanner.nextLine();
            }
        }

        System.out.println("계산기를 종료합니다.");
        scanner.close();
    }
}