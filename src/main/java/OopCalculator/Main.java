package OopCalculator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Calculator calculator=new Calculator();

        Scanner scanner=new Scanner(System.in);

        System.out.println("Enter First Number : ");
        double number1=scanner.nextDouble();

        System.out.println("Enter Second Number : ");
        double number2=scanner.nextDouble();

        System.out.println("\nChoose Operation : ");
        System.out.println("1. Addition");
        System.out.println("2. Substraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        System.out.println("Enter Choice : ");
        int choice=scanner.nextInt();

        double result;

        try {
                switch (choice){

                    case 1:
                        result= calculator.add(number1,number2);
                        System.out.println("Result = "+result);
                        break;

                    case 2:
                        result= calculator.substract(number1,number2);
                        System.out.println("Result = "+result);
                        break;

                    case 3:
                        result=calculator.multiply(number1,number2);
                        System.out.println("Result = "+result);
                        break;

                    case 4:
                        result=calculator.division(number1,number2);
                        System.out.println("Result = "+result);
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }
        }catch (ArithmeticException e){
            e.printStackTrace();
        }

    }
}
