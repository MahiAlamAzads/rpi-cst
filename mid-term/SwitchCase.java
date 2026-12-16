public class SwitchCase {
    public static void main(String[] args) {
        int number = 4;
        switch (number) {
            case 1:
                System.out.println("failed");
                break;
            case 2:
                System.out.println("semi-failed");
                break;
            case 3:
                System.out.println("passed");
                break;
            case 4:
            case 5:
                System.out.println("A+");
                break;
            default:
                System.out.println("invalid");
                throw new AssertionError();
        }
    }
}
