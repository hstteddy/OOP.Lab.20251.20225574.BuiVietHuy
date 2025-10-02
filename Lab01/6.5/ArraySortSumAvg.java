import java.util.Arrays;
import java.util.Scanner;

public class ArraySortSumAvg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] my_array1 = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element #" + (i + 1) + ": ");
            my_array1[i] = sc.nextInt();
        }

        System.out.println("Original array: " + Arrays.toString(my_array1));

        Arrays.sort(my_array1);
        System.out.println("Sorted array: " + Arrays.toString(my_array1));

        int sum = 0;
        for (int num : my_array1) {
            sum += num;
        }
        double avg = (n > 0) ? (double) sum / n : 0;

        System.out.println("Sum = " + sum);
        System.out.println("Average = " + avg);

        sc.close();
    }
}