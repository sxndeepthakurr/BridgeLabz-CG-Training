
import java.util.*;

public class DailyProfitBestUnbrokenStreak {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of days: ");
        int n = sc.nextInt();

        int[] profit = new int[n];

        System.out.println("Enter daily profit/loss:");

        for (int i = 0; i < n; i++) {
            profit[i] = sc.nextInt();
        }

        // Initialize with the first element
        int currentSum = profit[0];
        int maxSum = profit[0];

        // Apply Kadane's Algorithm
        for (int i = 1; i < n; i++) {

            // Extend the previous streak or start a new one
            currentSum = Math.max(
                profit[i],
                currentSum + profit[i]
            );

            // Update maximum streak total
            maxSum = Math.max(maxSum, currentSum);
        }

        System.out.println(
            "Best Unbroken Streak Total: " + maxSum
        );

        sc.close();
    }
}
