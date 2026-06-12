package SwitchCalculator;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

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

        switch (choice){
            case 1:
                result=number1+number2;
                System.out.println("Result = "+result);
                break;
            case 2:
                result=number1-number2;
                System.out.println("Result = "+result);
                break;
            case 3:
                result=number1*number2;
                System.out.println("Result = "+result);
                break;
            case 4:
                if(number2 == 0){
                    System.out.println("Cannot divide by zero");
                    break;
                }else{
                    result=number1/number2;
                    System.out.println("Result = "+result);
                    break;
                }
            default:
                System.out.println("Invalid Choice");
        }
            scanner.close();
    }
}
