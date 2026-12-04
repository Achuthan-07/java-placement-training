import java.util.Scanner;

public class Q40_SeasonByMonth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter month number (1-12): ");
        int month = sc.nextInt();

        switch (month) {
            case 12, 1, 2:
                System.out.println("Winter");
                break;
            case 3, 4, 5:
                System.out.println("Summer");
                break;
            case 6, 7, 8:
                System.out.println("Monsoon");
                break;
            case 9, 10, 11:
                System.out.println("Autumn");
                break;
            default:
                System.out.println("Invalid month number");
        }

        sc.close();
    }
}
