import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Calculator {

    private static final ArrayList<String> historyList = new ArrayList<>();

    private static boolean CheckIsOperator(String operator) {
        return operator.equals("+") || operator.equals("-") || operator.equals("*")
                || operator.equals("/") || operator.equals("%") || operator.equals("^")
                || operator.equals("sqrt");
    }

    private static boolean CheckContinueCalc(String continueStr) {
        return continueStr.equals("y") || continueStr.equals("n");
    }

    private static void Calculate(Scanner scanner) {
        boolean continueCalc = true;
        while(continueCalc)
        {
            System.out.println("=== Java 계산기 ===");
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
                String continueStr = scanner.next();
                continueStr = continueStr.toLowerCase();
                while (!CheckContinueCalc(continueStr)) {
                    System.out.print("다시 입력해주세요. (y/n): ");
                    continueStr = scanner.next();
                }

                // n 이면 계산 종료
                if (continueStr.equals("n")) {
                    continueCalc = false;
                }

            } catch (InputMismatchException e) {
                System.out.println("숫자를 입력해주세요.");
                scanner.nextLine(); // 잘못된 입력 제거
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean inProgress = true;
        while (inProgress) {
            System.out.println("=== 계산기 메뉴 ===");
            System.out.println("1. 계산하기");
            System.out.println("2. 계산 이력 보기");
            System.out.println("3. 이력 지우기");
            System.out.println("0. 종료");

            System.out.print("선택: ");
            var selectMenu = scanner.nextInt();

            switch (selectMenu) {
                case 1:
                    Calculate(scanner);
                    break;
                case 2:
                    System.out.println("=== 계산 이력 ===");
                    for (var data : historyList) {
                        System.out.println(data);
                    }
                    break;
                case 3:
                    historyList.clear();
                    System.out.println("이력 지우기 완료");
                    break;
                default:
                    inProgress = false;
                    break;
            }
        }

        System.out.println("계산기를 종료합니다.");
        scanner.close();
    }
}
