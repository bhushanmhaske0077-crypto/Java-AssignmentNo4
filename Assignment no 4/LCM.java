/*
Q3)Write a program to calculate LCM of two numbers.

Ans:-*/
import java.util.Scanner;
class LCM 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First Number: ");
        int a = sc.nextInt();

        System.out.print("Enter Second Number: ");
        int b = sc.nextInt();

        int c = a;
        int d = b;

        while (a != b) 
        {
            if (a > b)
                a = a - b;
            else
                b = b - a;
        }
        int gcd = a;
        int lcm = (c * d) / gcd;

        System.out.println("LCM is: " + lcm);
    }
}
