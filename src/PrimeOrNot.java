import java.util.Scanner;

public class PrimeOrNot {


    public static void main(String[] args) {

        System.out.print("WELCOME TO PRIME OR NOT ");
        System.out.print("\n");
            Scanner scan = new Scanner(System.in);

            System.out.print("Enter a number to check prime or NOT A Prime Number:  ");
            System.out.print("Enter a number to check prime or not:  ");
            int num = scan.nextInt();

            int count = 0;

            if (num > 1)
            {
                for (int i = 1; i <= num; i++) {
                    if (num % i ==0)
                        count++;
                }
                if (count == 2) {
                        System.out.println("YES " + num + " Prime number");
                    } else {
                        System.out.println("NOT " + num + " Prime number");
                    }
                }

             else {
                System.out.println("NOT A PRIME NUMBER");
            }
        }
    }
