package function;

public class Example1 {
    public static boolean isPrime(int n)   {
        int div = 2;
        while (n%div !=0 ){
            div++;
        }
            return n==div;

    }
    public static int calcPower(int base,int power){
        int ans = 1;
        for (int i = 1; i <= power; i++){
            ans *= base;
        }
        return ans;
    }

    public static void main(String[] args) {
        int ans=Example2.getNum();
        if (isPrime(ans)){
            System.out.println("Prime Number");
        }else {
            System.out.println("Not Prime Number");
        }
        int calcPower = Example1.calcPower(2,5);
        System.out.println(calcPower);
    }
}
