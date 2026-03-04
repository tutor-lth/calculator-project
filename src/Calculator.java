import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Float> resultList = new ArrayList<>();
        int selectNum = -1;
        List<Integer> selectNumList = List.of(1, 2, 3, 0);
        // 계산기 메뉴 관리 및 사용자 입력 예외 처리
        while (true) {
            System.out.print("=== 계산기 메뉴 ===\n1. 계산하기\n2. 계산 이력 보기\n3. 이력 지우기\n0. 종료\n번호 선택: ");
            try {
                selectNum = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("숫자를 입력해주세요.");
                scanner.nextLine(); // 잘못된 입력값 제거
                continue;
            }
            if (!selectNumList.contains(selectNum)) {
                System.out.println("지정된 숫자만 입력해주세요." + selectNumList);
                continue;
            }
            switch (selectNum) {
                case 1:
                    resultList.addAll(cal()); // 계산하기 종료시 계산 이력 리스트에 결과값 추가
                    break;
                case 2:
                    System.out.println("계산 이력" + resultList);
                    break;
                case 3:
                    resultList.clear();
                    System.out.println("계산 이력을 지웁니다." + resultList);
                    break;
                case 0:
                    System.out.println("종료합니다.");
                    return;
            }
        }

    }

    // 계산기(계산 이력 리스트 반환)
    public static List<Float> cal() {
        Scanner scanner = new Scanner(System.in);
        // 연산자 리스트, 빈 계산 이력 리스트 및 계산 요소 변수 생성
        List<String> operatorList = List.of("+", "-", "*", "/", "^", "%", "sqrt");
        float firstNum = 0;
        float secondNum = 0;
        String operator = "";
        float result = 0;
        List<Float> resultList = new ArrayList<>();
        // 이전 결과 사용 여부 변수
        String preResultYN = "n";
        // 계산기
        System.out.println("=== Java 계산기 ===");
        while (true) {
            // 사용자로부터 입력 받기, 예외 처리
            try {
                if (preResultYN.equals("n")) {
                    System.out.print("첫 번째 숫자: ");
                    firstNum = scanner.nextInt();
                    System.out.print("연산자: ");
                    operator = scanner.next();
                    System.out.print("두 번째 숫자: ");
                } else {
                    // 이전 결과를 첫 번째 숫자에 대입
                    firstNum = result;
                    System.out.print("연산자: ");
                    operator = scanner.next();
                    System.out.print("숫자: ");
                }
                secondNum = scanner.nextInt();
                // 잘못된 연산자 예외 처리
                operatorException(operator, operatorList);
            } catch (InputMismatchException e) {
                System.out.println("숫자를 입력해주세요.");
                scanner.nextLine(); // 잘못된 입력값 제거
                continue;
            } catch (Exception e) {
                System.out.println("연산자를 정확히 입력해주세요." + operatorList);
                continue;
            }
            // 연산자 별 계산 기능, 결과값을 계산 이력 리스트에 추가
            switch (operator) {
                case "+":
                    result = (firstNum + secondNum);
                    resultList.add(result);
                    break;
                case "-":
                    result = (firstNum - secondNum);
                    resultList.add(result);
                    break;
                case "/":
                    // 0 나누기 예외 처리
                    if (secondNum == 0) {
                        System.out.println("0으로 나눌 수 없습니다.");
                        continue;
                    } else {
                        result = (firstNum / secondNum);
                        resultList.add(result);
                        break;
                    }
                case "*":
                    result = (firstNum * secondNum);
                    resultList.add(result);
                    break;
                case "%":
                    result = (firstNum % secondNum);
                    resultList.add(result);
                    break;
                case "^":
                    result = (float) Math.pow(firstNum, secondNum);
                    resultList.add(result);
                    break;
                case "sqrt":
                    result = (float) Math.sqrt(firstNum);
                    resultList.add(result);
                    break;
            }
            // 결과값 출력 및 진행 여부 확인
            System.out.printf("결과: %.1f %s %.1f = %.1f %n", firstNum, operator, secondNum, result);
            System.out.print("계속 계산하시겠습니까? (y/n): ");
            String continueYN = scanner.next();
            if (continueYN.equals("n")) {
                break;
            }
            // 이전 결과 사용 여부 입력 받기
            System.out.printf("이전 결과(%.1f)를 사용하시겠습니까? (y/n): ", result);
            preResultYN = scanner.next();
        }
        // 계산기 종료 시 계산 이력 리스트 반환
        System.out.println("계산기를 종료합니다.");
        return resultList;
    }

    // 잘못된 연산자 예외 처리 메서드
    public static void operatorException(String operator, List<String> operatorList) throws Exception {
        if (!operatorList.contains(operator)) {
            throw new Exception("잘못된 연산자 입력!");
        }
    }

}
