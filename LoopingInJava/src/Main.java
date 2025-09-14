import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //for loops example
        for (int i = 0 ; i < 5; i++){
            System.out.println("Hello World" + i);
        }

        /* The above should print
        Hello World0
        Hello World1
        Hello World2
        Hello World3
        Hello World4
        * */
        System.out.println();

        // While loops example
        Scanner scanner = new Scanner(System.in);
        String input = "";
        while (input.equals("quit")){
            System.out.print("Input: ");
            input = scanner.next().toLowerCase();
            System.out.println(input);
        }
        /* The above is executed until the user enters quit*/
        System.out.println();

        //Do While loops example
        do {
            System.out.print("Input: ");
            input = scanner.next().toLowerCase();
            System.out.println(input);
        } while (!input.equals("quit"));

        System.out.println();

        //Break and continue example
        while(!input.equals("quit")){ // while(true)
            System.out.print("Input: ");
            input = scanner.next().toLowerCase();
            if (input.equals("pass"))
                continue;
            if (input.equals("quit"))
                break;
            System.out.println(input);
        }

        //For each loop - used on arrays or collections
        String[] fruites = {"Apple","Mango","Orange"};

        for (int i = 0;i < fruites.length; i++){
            System.out.println(fruites[i]);
        }

        System.out.println();

        for (String fruit: fruites)
            System.out.println(fruit);
    }
}