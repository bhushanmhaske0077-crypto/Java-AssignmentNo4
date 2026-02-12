
/*Q5)Write a program to print all even numbers between 1 and
50.
Ans:-*/
import java.util.Scanner;
class EvenNo 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the limit: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) 
        {
            if (i % 2 == 0) 
            {
                System.out.print(i + " ");
            }
        }
    }
}
