package function;

import static function.Example2.*;

public class Example3 {

    public static final double PI = 3.14159;

    public static void main(String[] args) {
        boolean loop = true;
        while (loop) {
            main_menu();
            switch (getChoice()){
                case 1:circle();break;
                case 2:triangle();break;
                case 3:exit();loop=false;break;

            }
        }
    }

    private static void rect() {
    }

    private static void triangle() {
        boolean loop = true;
        while (loop) {
            triangle_menu();
            switch(getChoice()){
                case 1:triangleArea();break;
                case 2:triangleVolume();break;
                case 3:back();loop = false ;break;

            }
        }
    }

    private static void triangleVolume() {
        System.out.println("Calculating triangle volume");
        double volume = 0;
        volume = getTriangleVolume(getTriangleArea(getHeight(),getBase()),getLength());
        System.out.println("Triangle volume is " + volume);

    }

    private static double getTriangleVolume(double area,double length) {
        return area*length;
    }

    private static double getLength(){
        System.out.println("Enter your length: ");
        return sc.nextDouble();
    }

    private static void triangleArea() {
        System.out.println("Calculating triangle area");
        double area = 0;
        area = getTriangleArea(getHeight(),getBase());
        System.out.println("The Triangle of area is" + area);
    }

    private static double getTriangleArea(double height, double base) {
        return height * base * 0.5;
    }

    public static double getHeight(){
        System.out.println("Enter height");
        return sc.nextDouble();
    }
    public static double getBase(){
        System.out.println("Enter base");
        return sc.nextDouble();
    }

    private static void triangle_menu() {
        System.out.println("    Triangle Menu ");
        System.out.println("------------------");
        System.out.println("1. triangle area");
        System.out.println("2. triangle volume");
        System.out.println("3. back");
        System.out.println("------------------");
    }

    private static void circle() {
        boolean loop = true;
        while (loop) {
            circle_menu();
            switch (getChoice()) {
                case 1:circleArea();break;
                case 2:circleCircumference();break;
                case 3:back();loop=false;break;

            }
        }
    }

    private static void back() {
        System.out.println("Back to Main menu:");
    }

    private static void circleCircumference() {
        System.out.println("Circle Circumference Calculation");
        double r = getRadius();
        double answer = getCircleCircumference(r);
        System.out.println("The Circumference is: " + answer);
    }

    private static double getCircleCircumference(double r) {
        return 2*PI*r;
    }

    private static void circleArea() {
        System.out.println("Circle Area Calculation");
        double r = getRadius();
        double answer = getCirCleArea(r);
        System.out.println("Area of circle is: " + answer);

    }

    private static double getCirCleArea(double r) {
        return PI*r*r;
    }

    private static double getRadius() {
        System.out.println("Enter Circle Radius");
        return sc.nextDouble();
    }

    private static void circle_menu() {
        System.out.println("    Circle Menu ");
        System.out.println("------------------");
        System.out.println("1. circle area");
        System.out.println("2. circle circumference");
        System.out.println("3. back");
        System.out.println("------------------");
    }

    private static void main_menu() {
        System.out.println("    Menu    ");
        System.out.println("------------------");
        System.out.println("1. circle");
        System.out.println("2. triangle");
        System.out.println("3. Exit");
        System.out.println("------------------");
    }
}
