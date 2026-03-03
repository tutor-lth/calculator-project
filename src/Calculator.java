import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Stack;

public class Calculator {

    public static float sum(float a, float b) {
        return a + b;
    }

    public static float sub(float a, float b) {
        return a - b;
    }

    public static float mul(float a, float b) {
        return a * b;
    }

    public static float div(float a, float b) {
        return a / b;
    }

    public static float mod(float a, float b) {
        return a % b;
    }

    public static float pow(float a, float b) {
        return (float) Math.pow(a, b);
    }

    public static float sqrt(float a) {
        return (float) Math.sqrt(a);
    }

    public static float makeResult(float firstNumber, float secondNumber, String operator) {
        float result;

        // 입력된 연산자에 따라 계산 수행
        switch (operator) {

            // 덧셈
            case "+":{
                result = sum(firstNumber, secondNumber);
                System.out.println("결과: "+ firstNumber + " " + operator + " " + secondNumber + " = " + result + " ");
                break;
            }

            // 뺄셈
            case "-":{
                result = sub(firstNumber, secondNumber);
                System.out.println("결과: "+ firstNumber + " " + operator + " " + secondNumber + " = " + result + " ");
                break;
            }

            // 곱셈
            case "*":{
                result = mul(firstNumber, secondNumber);
                System.out.println("결과: "+ firstNumber + " " + operator + " " + secondNumber + " = " + result + " ");
                break;
            }

            // 나눗셈
            case "/": {
                // 0으로 나누는 경우 예외 처리
                if(secondNumber == 0) {
                    System.out.println("0으로 나눌 수 없습니다.");
                    return Float.NaN;
                }
                else {
                    result = div(firstNumber, secondNumber);
                    System.out.println("결과: "+ firstNumber + " " + operator + " " + secondNumber + " = " + result + " ");
                    break;
                }
            }

            // 나머지 연산
            case "%":{
                result = mod(firstNumber, secondNumber);
                System.out.println("결과: "+ firstNumber + " " + operator + " " + secondNumber + " = " + result + " ");
                break;
            }

            // 거듭제곱
            case "^":{
                result = pow(firstNumber, secondNumber);
                System.out.println("결과: "+ firstNumber + " " + operator + " " + secondNumber + " = " + result + " ");
                break;
            }

            // 제곱근
            case "sqrt":{
                if(firstNumber < 0) {
                    System.out.println("음수는 제곱근을 구할 수 없습니다");
                    return Float.NaN;
                }
                result = sqrt(firstNumber);
                System.out.println("결과: "+ operator + firstNumber +  " = " + result + " ");
                break;
            }

            // 지원하지 않는 연산자
            default : {
                System.out.println("지원하지 않는 연산자입니다.");
                return Float.NaN;
            }
        }

        // 계산 결과 반환
        return result;
    }

    public static int selectMenu(Scanner scanner){
        int selectMenu;

        while(true){
            System.out.println("\n=== Java 계산기 메뉴 ===");
            System.out.println("1. 계산하기");
            System.out.println("2. 계산 이력 보기");
            System.out.println("3. 이력 지우기");
            System.out.println("0. 종료");
            System.out.print("선택: ");

            if(!scanner.hasNextInt())
            {
                System.out.println("숫자를 입력하세요");
                scanner.next();
                continue;
            }

            selectMenu = scanner.nextInt();
            if(selectMenu>=0 && selectMenu<4){
                return selectMenu;
            }

            //(0~3)사이의 숫자가 아니면 처음부터
            System.out.println("0~3 사이 숫자를 입력하세요.");
        }
    }

    public static float inputNumber(Scanner scanner){
        Float number;
        while(true){
            try{
                //숫자 입력
                number = scanner.nextFloat();
            }catch(InputMismatchException e){
                // 숫자가 아닌 값 입력 시 처리
                System.out.println("숫자를 입력해주세요.");
                scanner.next();
                continue;
            }
            return number;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        float firstNumber;
        float secondNumber;
        String operator;
        float result;
        String YOrN;
        int selectMenu;

        // 계산 결과 이력을 저장할 스택
        Stack<Float> stack = new Stack<>();

        // 프로그램이 계속 실행되도록 무한 루프
        while(true){
            // 메뉴 출력
            selectMenu = selectMenu(scanner);
            switch (selectMenu) {
                // 1번: 계산하기
                case 1: while(true){

                    System.out.println("\n첫 번째 숫자를 입력하세요: ");
                    firstNumber = inputNumber(scanner);

                    // 연산자 입력
                    System.out.println("연산자를 입력하세요 (+, -, *, /, %, ^, sqrt): ");
                    operator = scanner.next();

                    // sqrt연산일 경우 두번째 숫자를 받지않음
                    if(operator.equals("sqrt")) {
                        secondNumber = 0;
                    }else {
                        // 두 번째 숫자 입력
                        System.out.println("두 번째 숫자를 입력하세요: ");
                        secondNumber = inputNumber(scanner);
                    }

                    result = makeResult(firstNumber, secondNumber, operator);

                    // 계산 실패 시 처음부터 다시 입력
                    if(Float.isNaN(result)) {
                        System.out.println("계산에 실패했습니다. 처음으로 돌아갑니다");
                        continue;
                    }

                    // 계산 결과를 스택에 저장
                    stack.push(result);

                    // 계속 계산 여부 확인
                    while(true){

                        System.out.println("\n계속 계산하시겠습니까? (y/n): ");
                        YOrN =scanner.next();

                        // 계속 계산
                        if(YOrN.equals("y")){

                            // 이전 결과를 첫 번째 숫자로 사용
                            firstNumber = result;

                            System.out.println("연산자를 입력하세요 (+, -, *, /, %, ^, sqrt): ");
                            operator = scanner.next();

                            if(operator.equals("sqrt")) {
                                secondNumber = 0;
                            }else{
                                // 두 번째 숫자 입력
                                System.out.println("두 번째 숫자를 입력하세요: ");
                                secondNumber = inputNumber(scanner);
                            }

                            result = makeResult(firstNumber, secondNumber, operator);

                            if(Float.isNaN(result)) {
                                System.out.println("계산에 실패했습니다. 처음으로 돌아갑니다");
                                break;
                            }

                            // 결과 저장
                            stack.push(result);

                        }else if(YOrN.equals("n")){
                            // 계산 종료 → 메뉴로 돌아감
                            break;
                        }
                        else System.out.println("y/n중에 입력하세요");
                    }
                    break;
                }
                    continue;

                    // 2번: 계산 이력 보기
                case 2: {
                    if(stack.isEmpty())
                        System.out.println("이력이 없습니다");
                    else
                        stack.forEach(System.out::println);
                    continue;
                }

                // 3번: 계산 이력 삭제
                case 3: {
                    stack.clear();
                    System.out.println("이력을 삭제했습니다");
                    continue;
                }

                // 0번: 프로그램 종료
                case 0: {
                    scanner.close();
                    return;
                }
            }
        }
    }
}