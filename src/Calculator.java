import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Calculator {

    private static ArrayList<String> historyList = new ArrayList<>();

    private static boolean CheckIsOperator(String operator) {
        return operator.equals("+") || operator.equals("-") || operator.equals("*")
                || operator.equals("/") || operator.equals("%") || operator.equals("^")
                || operator.equals("sqrt");
    }

    private static boolean CheckContinueCalc(String continueStr) {
        return continueStr.equals("y") || continueStr.equals("n");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueCalc = true;

        System.out.println("=== Java 계산기 ===");
        while(continueCalc)
        {
            try {
                double result = 0.0;

                System.out.print("첫 번째 숫자를 입력하세요: ");
                double firstNum = scanner.nextDouble();

                System.out.print("연산자를 입력하세요 (+, -, *, /, %, ^, sqrt): ");
                String operator = scanner.next();
                if (!CheckIsOperator(operator)) {
                    System.out.println("잘못된 연산자입니다.");
                    continue;
                }

                double secondNum = 1.0;
                if (!operator.equals("sqrt")) {
                    System.out.print("두 번째 숫자를 입력하세요: ");
                    secondNum = scanner.nextDouble();

                    if (operator.equals("/") || operator.equals("%")) {
                        if (secondNum == 0) {
                            System.out.println("0 으로 나눌 수 없습니다.");
                            continue;
                        }
                    }
                }

                // 연산 로직 구현
                switch (operator) {
                    case "+":
                        result = firstNum + secondNum;
                        break;
                    case "-":
                        result = firstNum - secondNum;
                        break;
                    case "*":
                        result = firstNum * secondNum;
                        break;
                    case "/":
                        result = firstNum / secondNum;
                        break;
                    case "%":
                        result = firstNum % secondNum;
                        break;
                    case "^":
                        result = Math.pow(firstNum, secondNum);
                        break;
                    case "sqrt":
                        result = Math.sqrt(firstNum);
                        break;
                    default:
                        break;
                }

                // 결과 출력
                if (operator.equals("sqrt")) {
                    System.out.println("결과: " + firstNum + " " + operator + " = " + result);
                }
                else {
                    System.out.println("결과: " + firstNum + " " + operator + " " + secondNum + " = " + result);
                }

                // 연산 기록 보관
                historyList.add(firstNum + " " + operator + " " + secondNum + " = " + result);

                // 반복 처리 - y 또는 n 응답이 나올 때까지 입력받음
                System.out.print("계속 계산하시겠습니까? (y/n): ");
                String continueStr = scanner.nextLine();
                while (!CheckContinueCalc(continueStr)) {
                    System.out.print("다시 입력해주세요. (y/n): ");
                    continueStr = scanner.nextLine();
                }

                // n 이면 계산 종료
                if (continueStr.equals("n")) {
                    continueCalc = false;
                }

            } catch (InputMismatchException e) {
                System.out.println("숫자를 입력해주세요.");
                scanner.nextLine(); // 잘못된 입력 제거
                continue;
            }
        }
        System.out.println("계산기를 종료합니다.");
        scanner.close();
    }
}
