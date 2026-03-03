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
        switch (operator) {
            case "+":{
                result = sum(firstNumber, secondNumber);
                System.out.println("결과: "+ firstNumber + " " + operator + " " + secondNumber + " = " + result + " ");
                break;
            }
            case "-":{
                result = sub(firstNumber, secondNumber);
                System.out.println("결과: "+ firstNumber + " " + operator + " " + secondNumber + " = " + result + " ");
                break;
            }
            case "*":{
                result = mul(firstNumber, secondNumber);
                System.out.println("결과: "+ firstNumber + " " + operator + " " + secondNumber + " = " + result + " ");
                break;
            }
            case "/": {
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
            case "%":{
                result = mod(firstNumber, secondNumber);
                System.out.println("결과: "+ firstNumber + " " + operator + " " + secondNumber + " = " + result + " ");
                break;
            }
            case "^":{
                result = pow(firstNumber, secondNumber);
                System.out.println("결과: "+ firstNumber + " " + operator + " " + secondNumber + " = " + result + " ");
                break;
            }
            case "sqrt":{
                result = sqrt(firstNumber);
                System.out.println("결과: "+ operator + firstNumber +  " = " + result + " ");
                break;
            }
                default : {
                System.out.println("지원하지 않는 연산자입니다.");
                return Float.NaN;
            }

        }
        return result;
    }





    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        float firstNumber ;
        float secondNumber ;
        String operator ;
        float result;
        String yOrN;
        Stack<Float> stack = new Stack<>();

        while(true){
            System.out.println("\n=== Java 계산기 메뉴 ===");
            System.out.println("1. 계산하기");
            System.out.println("2. 계산 이력 보기");
            System.out.println("3. 이력 지우기");
            System.out.println("0. 종료");
            System.out.print("선택: ");
            switch (scanner.nextInt()) {
                case 1: while(true){
                    try{
                        System.out.println("첫 번째 숫자를 입력하세요: ");
                        firstNumber = scanner.nextFloat();
                    }catch(InputMismatchException e){
                        System.out.println("숫자를 입력해주세요.");
                        scanner.nextLine();
                        continue;
                    }

                    System.out.println("연산자를 입력하세요 (+, -, *, /, %, ^, sqrt): ");
                    operator = scanner.next();

                    if(operator.equals("sqrt")) {
                        secondNumber = 0;
                    }else {
                        try{
                            System.out.println("두 번째 숫자를 입력하세요: ");
                            secondNumber = scanner.nextFloat();
                        }catch(InputMismatchException e){
                            System.out.println("숫자를 입력해주세요.");
                            scanner.nextLine();
                            continue;
                        }
                    }

                    result = makeResult(firstNumber, secondNumber, operator);
                    if(Float.isNaN(result)) {
                        continue;
                    }stack.push(result);

                    while(true){
                        System.out.println("계속 계산하시겠습니까? (y/n): ");
                        yOrN=scanner.next();
                        if(yOrN.equals("y")){
                            firstNumber = result;
                            System.out.println("연산자를 입력하세요 (+, -, *, /, %, ^, sqrt): ");
                            operator = scanner.next();

                            if(operator.equals("sqrt")) {
                                secondNumber = 0;}else{
                                try{
                                    System.out.println("두 번째 숫자를 입력하세요: ");
                                    secondNumber = scanner.nextFloat();
                                }catch(InputMismatchException e){
                                    System.out.println("숫자를 입력해주세요.");
                                    scanner.nextLine();
                                    continue;
                                }
                            }
                            result = makeResult(firstNumber, secondNumber, operator);
                            if(Float.isNaN(result)) {
                                continue;
                            }
                            stack.push(result);
                        }else if(yOrN.equals("n")){break;}
                        else System.out.println("y/n중에 입력하세요");
                    }break;
                }continue;
                case 2: {if(stack.isEmpty()) System.out.println("이력이 없습니다");else stack.forEach(System.out::println); continue;}
                case 3: {stack.clear(); System.out.println("이력을 삭제했습니다"); continue;}
                case 0: {return;}
                }
            }
        }
    }

