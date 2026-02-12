//Q6)Write a program to calculate power of a number.
//Ans:
import java.util.Scanner;
class PowerOfNo 
{
    public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base: ");
        int base = sc.nextInt();

        System.out.print("Enter exponent: ");
        int ex = sc.nextInt();
        int power = 1;

        for (int i = 1; i <= ex; i++) 
        {
            power = power * base;
        }
        System.out.println("Power is: " + power);
    }
}
