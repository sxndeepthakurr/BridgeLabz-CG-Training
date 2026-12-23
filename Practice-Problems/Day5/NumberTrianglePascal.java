
import java.util.*;

public class NumberTrianglePascal{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        int[][] triangle = new int[n][];

        for (int i = 0; i < n; i++) {

            triangle[i] = new int[i + 1];

            for (int j = 0; j <= i; j++) {

                // First and last elements are always 1
                if (j == 0 || j == i) {
                    triangle[i][j] = 1;
                }

                // Calculate inner elements
                else {
                    triangle[i][j] =
                        triangle[i - 1][j - 1] +
                        triangle[i - 1][j];
                }
            }
        }

        // Print Pascal's Triangle
        for (int i = 0; i < n; i++) {

            for (int j = 0; j <= i; j++) {
                System.out.print(triangle[i][j] + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}

