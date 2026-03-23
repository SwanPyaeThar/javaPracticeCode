package function;
import java.util.Scanner;




public class Example2 {
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean loop = true;
        while (loop) {
            while (loop){
                menu();
                switch(getChoice()){
                    case 1:add();break;
                    case 2:substract();break;
                    case 3:multiply();break;
                    case 4:divide();break;
                    case 5:exit();loop=false;break;
                }
            }
        }
    }

    private static void add(){
        System.out.println("    Add Number  ");
        display(getAddResult(getNum(),getNum()));

    }

    private static int getAddResult(int num1, int num2) {
        return num1 + num2;
    }

    private static void display(int answer) {
        System.out.println("The answer is: " + answer);
    }


    static void exit(){
        System.out.println("Thank you for using this program.");
    }

    private static void substract() {
        System.out.println("    Add Number  ");
        display(getSubstractResult(getNum(),getNum()));

    }

    private static int getSubstractResult(int num1, int num2) {
        return num1 - num2;
    }

     static int getChoice() {
        System.out.println("Enter Choice:");
        return sc.nextInt();
    }

    private static int getNum(){
        System.out.println("Enter a number");
        return sc.nextInt();
    }

    private static void multiply() {
        System.out.println("    Multiply    ");
        display(getMultiplyResult(getNum(),getNum()));
    }
    private static int  getMultiplyResult(int num1, int num2) {
        return num1 * num2;
    }

    private static void divide() {
        System.out.println("    Divide Number  ");
        System.out.println("warnning : Divisor should not equal 0");
        display(getDivideResult(getNum(),getNum()));
    }
    private static int getDivideResult(int num1, int num2) {
       return num1 / num2;
    }

    private static void menu() {
        System.out.println("    Menu    ");
        System.out.println("------------------");
        System.out.println("1. Add");
        System.out.println("2. Substract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");
        System.out.println("5. Exit");
        System.out.println("------------------");
    }
}
