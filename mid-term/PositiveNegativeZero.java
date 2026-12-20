import java.util.Scanner;

public class PositiveNegativeZero {

    public void showStatus(int N) {
        if (N > 0) {
            System.out.println("positive");
        } else if (N == 0) {
            System.out.println("zero");
        } else {
            System.out.println("negative");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        PositiveNegativeZero obj = new PositiveNegativeZero();
        obj.showStatus(N);
        sc.close();
    }
}