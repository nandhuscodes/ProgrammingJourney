import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter n to find sum of n natural numbers: ");
        int n = input.nextInt();
        System.out.println("\nSum of n natural numbers: "+ sumOfNNatualNumbers(n));
    }
    public static int sumOfNNatualNumbers(int n){
        // Mathematical solution - sum of n = [n*(n+1)]/2
        return (n*(n+1))/2;
        // asymptotic analysis = C1
        // int sum = 0;
        // Loop logic
        /*for(int i = 1; i <= n; i++){
            sum+=i;
        }
        // asymptotic analysis = C1n+C2
        // nested loop
        for (int i = 1; i <=n ; i++){
            for(int j = 1; j <= i; j++){
                sum++;
            }
        }
        // asymptotic analysis = C1n^2+C2n+C3
        return sum;*/
    }
}