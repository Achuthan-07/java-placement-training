import java.util.Scanner;

public class Q07_RollNoAndName {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll No: ");
        int rollNo = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.println("Roll No: " + rollNo + ", Name: " + name);

        sc.close();
    }
}
