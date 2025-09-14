//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Sum
        int x,y;
        x = 5;
        y = 10;
        int sum = x + y;
        System.out.println(sum);

        //subtraction
        int a, b;
        a = 15;
        b = 10;
        int sub = a - b;
        System.out.println(sub);

        // multiplication
        int c, d;
        c = 5;
        d = 10;
        int mul = c * d;
        System.out.println(mul);

        //division
        int e, f;
        e = 20;
        f = 10;
        int div = e / f;
        System.out.println(div);

        //division of two different types
        int g, h;
        g = 17;
        h = 3;
        /*
        Here we introduce type conversion and casting
         */
        double div2 = (double) g / h;
        System.out.println(div2);

        // Modulus
        int i, j;
        i = 20;
        j = 7;
        int mod = i % j;
        System.out.println(mod);
    }
}