import java.util.Scanner;

public class Q24_BestTimeBuySellStock {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of days N: ");
        int n = sc.nextInt();
        int[] prices = new int[n];

        System.out.print("Enter " + n + " stock prices: ");
        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }

        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price;
            } else if (price - minPrice > maxProfit) {
                maxProfit = price - minPrice;
            }
        }

        System.out.println("Maximum profit: " + maxProfit);

        sc.close();
    }
}
