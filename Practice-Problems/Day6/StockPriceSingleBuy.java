
import java.util.Scanner;

public class StockPriceSingleBuy {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of days: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("At least 2 days are required.");
            sc.close();
            return;
        }

        int[] prices = new int[n];

        System.out.println("Enter daily prices:");

        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }

        int minPrice = prices[0];
        int maxProfit = 0;

        int buyPrice = 0;
        int sellPrice = 0;

        for (int i = 1; i < n; i++) {

            int currentProfit = prices[i] - minPrice;

            if (currentProfit > maxProfit) {
                maxProfit = currentProfit;
                buyPrice = minPrice;
                sellPrice = prices[i];
            }

            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }
        }

        if (maxProfit > 0) {
            System.out.println(
                "Best Trade Profit: Rs " + maxProfit
                + " (Buy @ Rs " + buyPrice
                + ", Sell @ Rs " + sellPrice + ")"
            );
        } else {
            System.out.println("Best Trade Profit: Rs 0");
        }

        sc.close();
    }
}

