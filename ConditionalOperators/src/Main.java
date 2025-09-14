//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    //Control FLow

    //Comparison Operators
        int x, y;
        x = 1;
        y = 1;
        System.out.println(x == y); // Equality Operator
        System.out.println(x != y); //Inequality Operator
        System.out.println(x > y); // Greater Than Operator
        System.out.println(x < y); // Less Than Operator
        System.out.println(x >= y); //Greater Than or equal to operator
        System.out.println(x <= y); // Less Than or equal to operator

        System.out.println();
    // Logical Operators
        int temperature = 22;
        boolean isWarm = temperature > 20 && temperature < 30;
        System.out.println(isWarm);

        System.out.println();
        //Loan calculator example
        boolean hasHighIncome = false;
        boolean hasGoodCredit = true;
        boolean hasCriminalRecord = false;
        boolean isEligible = hasHighIncome || hasGoodCredit; // OR operator
        System.out.println(isEligible);
        System.out.println(hasHighIncome && hasGoodCredit); // AND operator
        System.out.println((hasHighIncome || hasGoodCredit) && hasCriminalRecord); // combination of different examples
        System.out.println((hasHighIncome || hasGoodCredit) && !hasCriminalRecord); // Usage of not operator

        System.out.println();

    // If Statements
        int temp = 32;

        if(temp>30) {
            System.out.println("Its a hot day");
            System.out.println("Drink water");
        } else if (temp >20 && temp <=30){
            System.out.println("Beautiful Day!");
        } else {
            System.out.println("cold day");
        }

        System.out.println();
    // Simplifying If Statements
        int income = 120_000;
        boolean hhi = (income > 100_000);
        System.out.println(hhi);

        System.out.println();

    // Ternary Operator
        int income2 = 120_000;
        String className = income2 > 100_000 ? "First" : "Economy";
        System.out.println(className);

        System.out.println();
    // Switch Statements
        String role = "admin";

        switch (role) {
            case "admin":
                System.out.println("You're an admin");
                break;
            case "moderator":
                System.out.println("You're a moderator");
                break;
            default:
                System.out.println("You're a guest");
        }

    }

}