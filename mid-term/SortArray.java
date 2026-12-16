
import java.util.Arrays;
import java.util.Scanner;

public class SortArray {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] x = new int[10];

        System.out.println("Enter 10 number: ");
        for (int i = 0; i < 10; i++) {
            x[i] = sc.nextInt();
        }

        Arrays.sort(x);
        for (int i = 0; i < x.length; i++) {
            System.out.print(x[i] + " ");
        }
    }
}
