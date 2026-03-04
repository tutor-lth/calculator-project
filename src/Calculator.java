import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Calculator {

    private double currentResult;
    private boolean hasPreviousResult;
    private List<Double> results;

    public Calculator() {
        currentResult = 0;
        hasPreviousResult = false;
        this.results = new ArrayList<>();
    }

    public double calculate(double first, String operator, double second) {
        currentResult = operate(first, operator, second);
        results.add(currentResult);
        hasPreviousResult = true;
        return currentResult;
    }

    // 사칙연산 - 반복 빼내기
    // 사칙연산 - 개선 (%, ^,*) 추가
    private double operate(double first, String operator, double second) {
        switch (operator) {
            case "+":
                return first + second;
            case "-":
                return first - second;
            case "*":
                return first * second;
            case "/":
                if (second == 0) {
                    throw new ArithmeticException("0으로 나눌 수 없습니다.");
                }
                return first / second;
            case "%":
                if (second == 0) {
                    throw new ArithmeticException("0으로 나눌 수 없습니다.");
                }
                return first % second;
            case "^":
                return Math.pow(first, second);
            case "sqrt":
                if (first < 0) {
                    throw new ArithmeticException("음수의 제곱근은 계산할 수 없습니다.");
                }
                return Math.sqrt(first);
            default:
                throw new IllegalArgumentException("지원하지 않는 연산자입니다.");
        }
    }

    private double calculateWithPreviousResult(String operator, double number) {

        if (!hasPreviousResult) {
            throw new IllegalStateException("이전 결과가 없습니다.");
        }

        currentResult = operate(currentResult, operator, number);
        results.add(currentResult);
        return currentResult;
    }

    //초기화
    public void clearResults() {
        results.clear();
        currentResult = 0;
        hasPreviousResult = false;
    }

    public List<Double> getResults() {
        return results;
    }

    public double getCurrentResult() {
        return currentResult;
    }

    public boolean hasPreviousResult() {
        return hasPreviousResult;
    }

    // 메뉴판 부르기 메서드 추출
    private static void printMenu() {
        System.out.println("=== 계산기 메뉴 ===");
        System.out.println("1. 계산하기");
        System.out.println("2. 계산 이력 보기");
        System.out.println("3. 이력 지우기");
        System.out.println("0. 종료");
        System.out.print("선택: ");
    }

    //반복 로직 - 코드 리팩토링
    private static boolean isContinue(Scanner scanner) {
        System.out.print("계속 계산하시겠습니까? (y/n): ");
        String cont = scanner.next();
        System.out.println();
        return cont.equalsIgnoreCase("y");
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();

        while (true) {
            try {
                printMenu();
                int choice = scanner.nextInt();
                System.out.println();

                switch (choice) {
                    case 1:
                        // 계산하기
                        while (true) {
                            try {
                                if (calculator.hasPreviousResult()) {
                                    System.out.print("이전 결과(" + calculator.getCurrentResult() + ")를 사용하시겠습니까? (y/n): ");
                                    String answer = scanner.next();

                                    if (answer.equalsIgnoreCase("y")) {
                                        System.out.print("연산자를 입력하세요 (+, -, *, /, %, ^, sqrt): ");
                                        String operator = scanner.next();

                                        double prev = calculator.getCurrentResult();

                                        if (operator.equalsIgnoreCase("sqrt")) {
                                            // fix- sqrt는 단항 연산자: 숫자 입력 생략
                                            double result = calculator.calculateWithPreviousResult("sqrt", 0);
                                            System.out.println("결과: sqrt(" + prev + ") = " + result);
                                            System.out.println();
                                        } else {
                                            System.out.print("숫자를 입력하세요: ");
                                            double number = scanner.nextDouble();

                                            double result = calculator.calculateWithPreviousResult(operator, number);
                                            System.out.println("결과: " + prev + " " + operator + " " + number + " = " + result);
                                            System.out.println();
                                        }
                                    } else {
                                        System.out.print("첫 번째 숫자를 입력하세요: ");
                                        double first = scanner.nextDouble();

                                        System.out.print("연산자를 입력하세요 (+, -, *, /, %, ^, sqrt): ");
                                        String operator = scanner.next();

                                        if (operator.equalsIgnoreCase("sqrt")) {
                                            double result = calculator.calculate(first, "sqrt", 0);
                                            System.out.println("결과: sqrt(" + first + ") = " + result);
                                            System.out.println();
                                        } else {
                                            System.out.print("두 번째 숫자를 입력하세요: ");
                                            double second = scanner.nextDouble();

                                            double result = calculator.calculate(first, operator, second);
                                            System.out.println("결과: " + first + " " + operator + " " + second + " = " + result);
                                            System.out.println();
                                        }
                                    }
                                } else {
                                    // First Run (Cold Start / Base Case)
                                    System.out.print("첫 번째 숫자를 입력하세요: ");
                                    double first = scanner.nextDouble();

                                    System.out.print("연산자를 입력하세요 (+, -, *, /, %, ^, sqrt): ");
                                    String operator = scanner.next();

                                    if (operator.equalsIgnoreCase("sqrt")) {
                                        double result = calculator.calculate(first, "sqrt", 0);
                                        System.out.println("결과: sqrt(" + first + ") = " + result);
                                        System.out.println();
                                    } else {
                                        System.out.print("두 번째 숫자를 입력하세요: ");
                                        double second = scanner.nextDouble();

                                        double result = calculator.calculate(first, operator, second);
                                        System.out.println("결과: " + first + " " + operator + " " + second + " = " + result);
                                        System.out.println();
                                    }
                                }

                                if (!isContinue(scanner)) {
                                    break; // 계산 루프 종료 -> 메뉴로 복귀
                                }

                            } catch (InputMismatchException e) {
                                System.out.println("숫자를 입력해주세요.");
                                scanner.nextLine();
                                System.out.println();
                            } catch (ArithmeticException | IllegalArgumentException | IllegalStateException e) {
                                System.out.println(e.getMessage());
                                scanner.nextLine();
                                System.out.println();
                            }
                        }
                        break;


                    case 2:
                        // 계산 이력 보기
                        List<Double> results = calculator.getResults();
                        if (results.isEmpty()) {
                            System.out.println("이력이 없습니다.\n");
                        } else {
                            System.out.println("=== 계산 이력 ===");
                            for (int i = 0; i < results.size(); i++) {
                                System.out.println((i + 1) + ". " + results.get(i));
                            }
                            System.out.println();
                        }
                        break;


                    case 3:
                        // 이력 지우기
                        calculator.clearResults();
                        System.out.println("이력을 삭제했습니다.\n");
                        break;

                    case 0:
                        System.out.println("계산기를 종료합니다.");
                        scanner.close();
                        return;

                    default:
                        System.out.println("메뉴 번호를 다시 선택해주세요.\n");
                }

            } catch (InputMismatchException e) {
                System.out.println("숫자를 입력해주세요.");
                scanner.nextLine(); // 잘못된 입력 제거
                System.out.println();
            }
        }
    }
}




