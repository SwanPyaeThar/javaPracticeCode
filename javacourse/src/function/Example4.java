package function;
import java.util.Scanner;

public class Example4 {
    public static void main(String[] args) {

        int n,r,c;
        System.out.println("Enter value for n");
        Scanner sc = new Scanner(System.in);
        n=sc.nextInt();
        System.out.println("Enter value for r");
        r=sc.nextInt();
        c = combination(n,r);
        System.out.println("The result is: "+c);
        sc.close();

    }
    private static int factorial(int n){
        int ans = 1;
        for(int i = n ; i >=1;i--){
            ans *= i;

        }
        return ans;
    }
    private static int combination(int n,int r){
        return factorial(n)/(factorial(r)*factorial(n-r));
    }
}
