import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<String> history = new ArrayList<>();
        boolean isRunning = true;

        System.out.println("=== Java 계산기 ===");

        while (isRunning) {

            System.out.println("\n=== 계산기 메뉴 ===");
            System.out.println("1. 계산하기");
            System.out.println("2. 계산 이력 보기");
            System.out.println("3. 이력 지우기");
            System.out.println("0. 종료");
            System.out.print("선택: ");

            int menu;

            try {
                menu = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("숫자를 입력해주세요.");
                scanner.nextLine();
                continue;
            }

            switch (menu) {

                case 1:
                    try {
                        System.out.print("첫 번째 숫자를 입력하세요: ");
                        double firstNumber = scanner.nextDouble();

                        System.out.print("연산자를 입력하세요 (+, -, *, /, %, ^, sqrt): ");
                        String operator = scanner.next();

                        double result;

                        if (operator.equals("sqrt")) {
                            result = Math.sqrt(firstNumber);
                            String record = "sqrt(" + firstNumber + ") = " + result;
                            System.out.println("결과: " + record);
                            history.add(record);
                            break;
                        }

                        System.out.print("두 번째 숫자를 입력하세요: ");
                        double secondNumber = scanner.nextDouble();

                        result = calculate(firstNumber, secondNumber, operator);

                        String record = firstNumber + " "
                                + operator + " "
                                + secondNumber + " = "
                                + result;

                        System.out.println("결과: " + record);
                        history.add(record);

                    } catch (InputMismatchException e) {
                        System.out.println("숫자를 입력해주세요.");
                        scanner.nextLine();
                    } catch (ArithmeticException | IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2:
                    if (history.isEmpty()) {
                        System.out.println("계산 이력이 없습니다.");
                    } else {
                        System.out.println("\n=== 계산 이력 ===");
                        for (String record : history) {
                            System.out.println(record);
                        }
                    }
                    break;

                case 3:
                    history.clear();
                    System.out.println("이력이 삭제되었습니다.");
                    break;

                case 0:
                    isRunning = false;
                    break;

                default:
                    System.out.println("올바른 메뉴를 선택해주세요.");
            }
        }

        System.out.println("계산기를 종료합니다.");
        scanner.close();
    }

    private static double calculate(double firstNumber,
                                    double secondNumber,
                                    String operator) {

        switch (operator) {
            case "+":
                return firstNumber + secondNumber;
            case "-":
                return firstNumber - secondNumber;
            case "*":
                return firstNumber * secondNumber;
            case "/":
                if (secondNumber == 0) {
                    throw new ArithmeticException("0으로 나눌 수 없습니다.");
                }
                return firstNumber / secondNumber;
            case "%":
                if (secondNumber == 0) {
                    throw new ArithmeticException("0으로 나눌 수 없습니다.");
                }
                return firstNumber % secondNumber;
            case "^":
                return Math.pow(firstNumber, secondNumber);
            default:
                throw new IllegalArgumentException("지원하지 않는 연산자입니다.");
        }
    }
}