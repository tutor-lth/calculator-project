import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Double> resultList = new ArrayList<>();

        while (true) {
            System.out.println("=== 계산기 메뉴 ===");
            System.out.println("1. 계산하기");
            System.out.println("2. 계산 이력 보기");
            System.out.println("3. 이력 지우기");
            System.out.println("0. 종료");
            int select = inputNumber(scanner, "선택: ");

            switch (select) {
                case 1:
                    int num1 = inputNumber(scanner, "첫 번째 숫자: ");
                    String operator = inputOperator(scanner, "연산자: ");

                    if (operator.equals("sqrt")) {
                        if (num1 < 0) {
                            System.out.println("음수의 제곱근은 실수 범위에서 계산할 수 없습니다.");
                            continue;
                        }

                        System.out.printf("결과: %d의 제곱근 = %.2f %n", num1, Math.sqrt(num1));
                        System.out.println();
                        resultList.add(Math.sqrt(num1));
                        continue;
                    }

                    int num2 = inputNumber(scanner, "두 번째 숫자: ");

                    if ((operator.equals("/") || operator.equals("%")) && num2 == 0) {
                        System.out.println("0은 분모로 입력할 수 없습니다. 다시 입력해주세요.");

                        while (true) {
                            num2 = inputNumber(scanner, "두 번째 숫자: ");

                            if (num2 != 0) break;
                            System.out.println("0은 분모로 입력할 수 없습니다. 다시 입력해주세요.");
                        }
                    }

                    double result = calculate(num1, operator, num2);
                    resultList.add(result);

                    System.out.printf("결과: %d %s %d = %.2f %n", num1, operator, num2, result);
                    System.out.println();
                    break;
                case 2:
                    if (resultList.isEmpty()) {
                        System.out.println("계산 이력이 없습니다.");
                        System.out.println();
                        break;
                    }

                    for (int i = 0; i < resultList.size(); i++) {
                        System.out.printf("%d. %.2f %n", i + 1, resultList.get(i));
                    }
                    System.out.println();
                    break;
                case 3:
                    resultList.clear();
                    break;
                case 0:
                    System.out.println("계산기를 종료합니다.");
                    scanner.close();
                    return;
                default:
                    System.out.println("지원하지 않는 메뉴입니다.");
                    System.out.println();
            }
        }
    }

    // 숫자를 입력받는다. 숫자가 아닌 값이 들어오면 안내 메시지를 출력하고 다시 입력받는다.
    private static int inputNumber(Scanner scanner, String msg) {
        while (true) {
            System.out.print(msg);

            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("숫자를 입력해주세요.");
                scanner.next();
            }
        }
    }

    // 연산자를 입력받는다. +, -, *, /, %, ^, sqrt 중 하나가 아니면 안내 메시지를 출력하고 다시 입력받는다.
    private static String inputOperator(Scanner scanner, String msg) {
        while (true) {
            System.out.print(msg);
            String operator = scanner.next();

            if (operator.equals("+") || operator.equals("-") || operator.equals("*") || operator.equals("/")
                    || operator.equals("%") || operator.equals("^") || operator.equals("sqrt")) {
                return operator;
            } else {
                System.out.println("지원하지 않는 연산자입니다.");
            }
        }
    }

    // 입력된 연산자에 따라 계산 결과를 반환한다.
    private static double calculate(int num1, String operator, int num2) {
        switch (operator) {
            case "+":
                return num1 + num2;
            case "-":
                return num1 - num2;
            case "*":
                return num1 * num2;
            case "/":
                return (double) num1 / num2;
            case "%":
                return num1 % num2;
            case "^":
                return Math.pow(num1, num2);
            default:
                throw new IllegalArgumentException("계산 과정에서 문제가 발생했습니다.");
        }
    }
}