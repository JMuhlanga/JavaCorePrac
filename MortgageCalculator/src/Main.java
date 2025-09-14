import java.text.NumberFormat;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        double principal;
        double rate;
        int period;
        float interest;
        double mortgage;
        final byte MONTHS_IN_YEAR = 12;
        final byte PERCENT = 100;

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the principal amount: ");
        principal = scanner.nextDouble();
        System.out.print("Enter the rate of interest: ");
        rate = scanner.nextDouble();
        interest = (float)rate / PERCENT / MONTHS_IN_YEAR;
        System.out.print("Enter the period (years): ");
        period = scanner.nextInt();
        int numberOfPayments = period * MONTHS_IN_YEAR;

        mortgage = principal * (interest * Math.pow(1 + interest, numberOfPayments))/ (Math.pow(1 + interest, numberOfPayments) - 1);

        NumberFormat currency = NumberFormat.getCurrencyInstance();
        String result = currency.format(mortgage);

        System.out.println("The mortgage is: " + result);

    }
}