import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculator {
    static Scanner scanner = null;

    public static void main(String[] args) {
        System.out.println("=== Java 계산기 ===");
        scanner = new Scanner(System.in);
        makeCalculation();
    }


    private static void makeCalculation() {
        try {
            System.out.println("첫 번째 숫자를 입력하세요: ");
            final double inputNum1 = scanner.nextDouble();
            continueCalculation(inputNum1);

        } catch (final InputMismatchException e) {
            System.out.println("숫자를 입력해주세요.");
            scanner.nextLine();
            makeCalculation();
        }
    }


    private static void continueCalculation(final double initValue) {
        System.out.print("연산자를 입력하세요 (+, -, *, /, %, ^, sqrt): ");
        Operator operator = Operator.fromString(scanner.next());

        if (operator == null) {
            System.out.println("잘못된 연산자입니다. 다시 입력해주세요.");
            continueCalculation(initValue);
            return;
        }

        double inputNum2 = 0;
        if (operator != Operator.SQRT) {
            System.out.print("두 번째 숫자를 입력하세요: ");
            inputNum2 = scanner.nextDouble();
        }

        double result = calculate(initValue, inputNum2, operator);
        System.out.println("결과: " + result);

        System.out.print("계속 계산하시겠습니까? (y/n): ");
        String isContinue = scanner.next();
        if (isContinue.equalsIgnoreCase("y")) {
            continueCalculation(result);
        } else {
            System.out.println("계산기를 종료합니다. 마지막 결과값은 " + result + " 입니다.");
            scanner.close();
        }
    }

    private static double calculate(double firstNum, double secondNum, Operator operator) {
        return switch (operator) {
            case PLUS -> firstNum + secondNum;
            case MINUS -> firstNum - secondNum;
            case MULTIPLY -> firstNum * secondNum;
            case DIVIDE -> {
                if (secondNum == 0) {
                    System.out.println("0으로는 나눌 수 없습니다.");
                    yield firstNum;
                }
                yield firstNum / secondNum;
            }
            case MOD -> firstNum % secondNum;
            case POW -> Math.pow(firstNum, secondNum);
            case SQRT -> Math.sqrt(firstNum);
            default -> firstNum;
        };
    }
}

