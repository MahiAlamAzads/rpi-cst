import java.util.Scanner;

public class EvenOrOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] x = new int[10];
        System.out.println("Enter some random integer numbers");
        for (int i = 0; i < x.length; i++) {
            x[i] = sc.nextInt();
        }

        for (int i = 0; i < x.length; i++) {
            if (x[i] % 2 == 0) {
                System.out.println((i + 1) + ". " + x[i] + " is Even;");
            } else {
                System.out.println((i + 1) + ". " + x[i] + " is Odd;");
            }
        }
    }
}
