import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        /*
        * If number is divisible by 5 then we get "Fizz"
        * If number is divisible by 3 then we get "Buzz"
        * If number is divisible by 3 and 5 we get "FizzBuzz"
        * else we print out the number as is
        *  */

        //Initialize number
        int number;

        // Prompt user to enter number

        System.out.println("Enter number: ");

        Scanner sc = new Scanner(System.in);
        number = sc.nextInt();

        if(number % 3 == 0 && number % 5 == 0) {
            System.out.println("FizzBuzz");
        } else if(number % 3 == 0) {
            System.out.println("Buzz");
        } else if(number % 5 == 0) {
                System.out.println("Fizz");
        }else{
            System.out.println(number);
        }

    }
}