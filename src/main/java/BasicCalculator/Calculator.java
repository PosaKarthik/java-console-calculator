package BasicCalculator;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);

        System.out.println("Enter first number : ");
        double number1=scanner.nextInt();

        System.out.println("Entet second number : ");
        double number2= scanner.nextInt();

        System.out.println("Choose operartion :(+,-,*,/)");
        char option=scanner.next().charAt(0);

        double result;

        if(option == '+'){
            result=number1+number2;
            System.out.println("Result = "+result);
        } else if (option == '-') {
            result=number1-number2;
            System.out.println("Result = "+result);
        } else if (option == '*') {
            result=number1*number2;
            System.out.println("Result = "+result);
        } else if (option == '/') {
            if (number2 == 0){
                System.out.println("Cannot divide by zero");
            }else{
                result=number1/number2;
                System.out.println("Result = "+result);
            }
        }
        else {
            System.out.println("Invalid operation");
        }

        scanner.close();

    }
    }
