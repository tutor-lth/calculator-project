
import java.util.InputMismatchException; // 숫자가 아닌 입력 처리 예외
import java.util.Scanner; // 입력
import java.util.ArrayList; // 기록 저장

public class Calculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // 입력받을 scanner 생성
        ArrayList<String> history = new ArrayList<>(); // 계산 기록 저장
        double lastResult = 0; // 이전 계산 결과 저장
        boolean usePreviousRecord = false;

        while (true) { // 전체 메뉴 루프
            System.out.println("=== Java 계산기 ===");
            System.out.println("=== 계산기 메뉴 ===");
            System.out.println("1. 계산하기");
            System.out.println("2. 계산 이력 보기");
            System.out.println("3. 이력 지우기");
            System.out.println("0. 종료");
            System.out.println("원하시는 메뉴를 숫자로 입력해주세요.");

            int select; // 선택한 메뉴 저장
            try {
                select = scanner.nextInt(); // 메뉴 입력
                scanner.nextLine(); // 엔터 처리
            } catch (InputMismatchException e) { // 숫자가 아닌 값 입력 시
                System.out.println("숫자를 입력해주세요.");
                scanner.nextLine(); // 잘못된 입력 제거
                continue; // 메뉴로 돌아감
            }

            if (select == 0) { // 0: 종료 선택 시
                System.out.println("계산기를 종료합니다."); // 문장 출력
                break; // 계산기 종료
            } else if (select == 2) { // 2: 계산 이력 보기 선택 시
                if (history.isEmpty()) { // 기록이 없다면
                    System.out.println("이력이 없습니다."); // 문장 출력
                } else {
                    System.out.println("=== 계산 이력 ==="); //이력이 있다면
                    for (String record : history) { // 기록 불러와서
                        System.out.println(record); // 저장된 계산 기록 출력
                    }
                }
                System.out.println("메뉴로 돌아갈까요?(y/n)"); // 메뉴로 돌아갈지 확인
                String goMenu1;// (y/n) 입력 받기

                while (true) {
                    goMenu1 = scanner.next();
                    if (goMenu1.equals("y")) { // 입력 값이 y라면
                        break; // 메뉴로 돌아감
                    } else if (goMenu1.equals("n")) { // 입력 값이 n이라면
                        System.out.println("계산기를 종료합니다."); // 문장 출력
                        System.exit(0); // 프로그램 종료
                    } else {
                        System.out.println("y 또는 n으로 입력해주세요.");
                    }
                }

            } else if (select == 3) { // 3 선택 시
                history.clear(); // 계산 기록 전부 삭제
                System.out.println("계산 이력을 모두 지웠습니다"); // 문장 출력
                System.out.println("메뉴로 돌아갈까요?(y/n)"); // 문장 출력
                String goMenu2;  // (y/n) 입력 받기

                while (true) {
                    goMenu2 = scanner.next();
                    if (goMenu2.equals("y")) { // y 입력 시
                        break;
                    } else if (goMenu2.equals("n")) { // n 입력 시
                        System.out.println("계산기를 종료합니다."); // 문장 출력
                        System.exit(0); // 프로그램 종료
                    } else {
                        System.out.println("y 또는 n으로 입력해주세요.");
                    }
                }
                scanner.nextLine(); // 버퍼처리
            } else if (select == 1) { // 1. 계산하기 선택 시
                System.out.println("== 계산하기 =="); // 문장 출력

                boolean continueCalculation = true; // 계산 반복 여부 체크

                while (continueCalculation) { // 계산 반복 루프
                    double number1; // 첫 번째 숫자를 number1에 담음 (출력 시 소수점으로 보여야 하므로 int가 아닌 double 사용)

                    if (!history.isEmpty()) { // history가 비어있지 않을 때
                        while (true) { // 루프 시작
                            System.out.println("이전 결과를 사용하시겠습니까?(y/n)");
                            String ans = scanner.nextLine().trim(); // 입력받고 공백 제거
                            if (ans.equals("y")) { // y 입력 시
                                usePreviousRecord = true; // 이전 결과를 사용함
                                number1 = lastResult; // number1에 이전 결과 저장
                                System.out.println("이전 결과 사용: " + number1);
                                break; // 루프 탈출
                            } else if (ans.equals("n")) { // n 입력 시
                                usePreviousRecord = false;
                                number1 = newNumber(scanner, "첫 번째"); // 새로운 첫 번쨰 숫자 입력 받기
                                break; // 루프 탈출
                            } else System.out.println("y 또는 n으로 입력해주세요."); // 잘못된 입력일 시 루프 계속됨
                        }
                    } else {
                        number1 = newNumber(scanner, "첫 번째"); // history가 비어있는 경우 첫 번째 숫자 입력 받음
                    }

                    String operation; // 입력된 연산자 저장
                    while (true) { // 잘못된 연산자 입력 시 처음으로 돌아가게 하는 루프
                        System.out.println("연산자를 입력하세요 (+, -, *, /, %, ^, sqrt): ");
                        operation = scanner.nextLine(); // 입력 받기
                        if (operation.equals("+") || operation.equals("-") || operation.equals("*") || operation.equals("/") || operation.equals("%") || operation.equals("^") || operation.equals("sqrt")) {
                            break; // 상기 연산자 기입자 입력 시 루프 종료
                        } else {
                            System.out.println("지원하지 않는 연산자입니다."); // 연산자 재입력
                        }
                    }

                    double number2 = 0;// number2에 두 번째 숫자 저장
                    if (!operation.equals("sqrt")) number2 = newNumber(scanner, "두 번째", operation);

                    double result = 0;
                    if (operation.equals("+")) { // 연산자가 + 일 때
                        result = number1 + number2; // 결과: number1 + number2
                    } else if (operation.equals("-")) { // 연산자가 - 일 때
                        result = number1 - number2; // 결과: number1 - number2
                    } else if (operation.equals("*")) { // 연산자가 * 일 때
                        result = number1 * number2; // 결과: number1 * number2
                    } else if (operation.equals("/")) { // 연산자가 / 일 때
                        result = number1 / number2; // 결과: number1 / number2
                    } else if (operation.equals("%")) { // 연산자가 % 일 때
                        result = number1 % number2; // 결과: number1 % number2
                    } else if (operation.equals("^")) { // 연산자가 ^ 일 때
                        result = Math.pow(number1, number2); // 결과: number1 ^ number2
                    } else if (operation.equals("sqrt")) { // 연산자가 sqrt 일 때
                        result = Math.sqrt(number1); // 결과: number1 제곱근 계산 (제곱근이기 때문에 숫자 하나만 필요)
                    }

                    lastResult = result; // 마지막 계산 결과를 lastResult에 저장

                    //1항 연산과 2항 연산을 다르게 기록
                    String record = operation.equals("sqrt") ? operation + "(" + number1 + ") = " + result
                            : number1 + " " + operation + " " + number2 + " = " + result;
                    System.out.println("결과: " + record);
                    history.add(record); // history에 추가

                    while (true) { // 계속 계산 루프 시작
                        System.out.println("계속 계산 하시겠습니까?(y/n): ");
                        String answer = scanner.nextLine().trim(); // 입력 후 공백 제거
                        if (answer.equals("y")) {
                            break; // y 입력 시 루프 최상단으로 돌아감
                    } else if (answer.equals("n")) {
                            continueCalculation = false;
                            System.out.println("계산을 종료합니다.");
                            break; // n 입력 시 문구 출력되며 루프 중지
                        } else System.out.println("y 또는 n으로 입력해주세요."); // 다른 문자 입력 시 출력
                    }

                    // 메뉴 복귀
                    if (!continueCalculation) { // continueCaculation이 false일 때 메뉴로 돌아가는지 확인
                        while (true) {
                            System.out.println("메뉴로 돌아갈까요?(y/n)");
                            String goMenu = scanner.nextLine().trim();
                            if (goMenu.equalsIgnoreCase("y")) {
                                break; // y 입력시 메뉴로 돌아가며 루프 중단
                            } else if (goMenu.equalsIgnoreCase("n")) {
                                System.out.println("계산기를 종료합니다.");
                                System.exit(0); // n 입력 시 프로그램 종료
                            } else System.out.println("y 또는 n으로 입력해주세요."); // 다른 문자 입력 시 출력
                        }
                    }
                } // 계산 반복 루프 끝
            }
        }
        scanner.close();
    }

    // 첫 번째 숫자 입력
    private static double newNumber(Scanner scanner, String label) {
        double number2;
        while (true) { // 숫자 입력 시 까지 반복
            System.out.println(label + " 숫자를 입력하세요: ");
            try {
                number2 = scanner.nextDouble(); // 입력받은 숫자 저장
                scanner.nextLine();
                break; // 숫자 입력 시 반복 종료
            } catch (InputMismatchException e) {
                System.out.println("숫자를 입력해주세요."); // 숫자가 아닐 시 출력
                scanner.nextLine(); // 잘못된 입력 제거
            }
        }
        return number2; // 입렫된 숫자 반환
    }

    // 두 번째 숫자 입력, 0 나누기 방지
    private static double newNumber(Scanner scanner, String label, String operation) {
        double number3;
        while (true) { // 숫자 입력 시 까지 반복
            System.out.println(label + " 숫자를 입력하세요: ");
            try {
                number3 = scanner.nextDouble(); // 입력받은 숫자 저장
                scanner.nextLine();
                if (operation.equals("/") && number3 == 0) {
                    System.out.println("0으로 나눌 수 없습니다."); // /와0 같이 입력 금지
                    continue; // 다시 루프
                }
                break; // 정상 입력 시 반복 종료
            } catch (InputMismatchException e) {
                System.out.println("숫자를 입력해주세요."); // 숫자가 아닐 시 출력
                scanner.nextLine(); // 잘못된 입력 제거
            }
        }
        return number3; // 입력된 숫자 반환
    }
}
