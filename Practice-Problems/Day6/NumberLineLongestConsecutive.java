
import java.util.*;

public class NumberLineLongestConsecutive {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Longest Consecutive Run Length: 0");
            sc.close();
            return;
        }

        int[] nums = new int[n];

        System.out.println("Enter badge numbers:");

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        Arrays.sort(nums);

        int currentLength = 1;
        int maxLength = 1;

        for (int i = 1; i < n; i++) {

            // Ignore duplicate values
            if (nums[i] == nums[i - 1]) {
                continue;
            }

            // Check consecutive values
            if ((long) nums[i] - nums[i - 1] == 1) {
                currentLength++;
            } else {
                currentLength = 1;
            }

            maxLength = Math.max(maxLength, currentLength);
        }

        System.out.println(
            "Longest Consecutive Run Length: " + maxLength
        );

        sc.close();
    }
}
