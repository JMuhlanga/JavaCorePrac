import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    // This is an examples of working with arrays
        int[] numbers = new int[5];
        numbers[0] = 1;
        numbers[1] = 2;

        System.out.println(Arrays.toString(numbers));

        // Declaring an already existing array
        int[] numbers2 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        System.out.println(Arrays.toString(numbers2));

        // Nested Arrays
        int[][] numbers3 = new int[2][3];
        numbers3[0][0] = 1;

        System.out.println(Arrays.deepToString(numbers3));
    }
}