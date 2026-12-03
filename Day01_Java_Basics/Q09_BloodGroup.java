import java.util.Scanner;

public class Q09_BloodGroup {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your blood group (e.g., O+): ");
        String bloodGroup = sc.next();

        System.out.println("Blood Group: " + bloodGroup);

        sc.close();
    }
}
