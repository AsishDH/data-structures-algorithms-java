package in.asish.basic;

import java.util.Scanner;

public class TestPrimeNumber {

    public static void main(String[] args) {
        System.out.print("Enter a number : ");
        if(isPrime(new Scanner(System.in).nextInt()))System.out.println("its a prime number");
        else System.out.println("its not a prime number");
    }
    public static boolean isPrime(int n){
        for(int i=2;i<=n/2;i++){
            if(n%i==0)return false;

        }
        return true;
    }
}

