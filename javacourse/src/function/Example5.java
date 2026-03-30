/*.Write a program that accepts first number, second number and greatest number and then
generate Fibonacci series. */
package function;
import java.util.*;
public class Example5 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first number: ");
        int firstNumber = sc.nextInt();
        System.out.println("Enter second number: ");
        int secondNumber = sc.nextInt();
        System.out.println("Enter greatest number:");
        int greatestNumber = sc.nextInt();
        fibonacci(firstNumber,secondNumber,greatestNumber);
        System.out.println();
        recursionFibonacci(firstNumber,secondNumber,greatestNumber);
        sc.close();



    }

    public static void fibonacci(int firstNumber,int secondNumber,int greatestNumber){
        int thirdNumber = 0;
        while (thirdNumber <= greatestNumber){
            System.out.print(thirdNumber + " ");
            thirdNumber = firstNumber + secondNumber;
            firstNumber = secondNumber;
            secondNumber = thirdNumber;
        }
    }
    public static void recursionFibonacci(int firstNumber,int secondNumber,int greatestNumber){
        int thirdNumber = firstNumber+secondNumber;
        if(thirdNumber <= greatestNumber){
            System.out.print(thirdNumber + " ");
            recursionFibonacci(secondNumber,thirdNumber,greatestNumber);
        }

    }
}
