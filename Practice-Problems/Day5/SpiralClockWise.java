import java.util.Scanner;
import java.util.ArrayList;

public class SpiralClockWise {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //int[][] arr = new int[3][3];

        // for (int i = 0; i < arr.length; i++) {
        //     for (int j = 0; j < arr[0].length; j++) {
        //         arr[i][j] = sc.nextInt();
        //     }
        // }


        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int top = 0;
        int bottom = matrix.length - 1;

        int left = 0;
        int right = matrix[0].length - 1;

        ArrayList<Integer> list = new ArrayList<>();

        while (top <= bottom && left <= right) {

            // 1. Traverse top row: Left to Right
            for (int i = left; i <= right; i++) {
                list.add(matrix[top][i]);
            }
            top++;

            // 2. Traverse right column: Top to Bottom
            for (int i = top; i <= bottom; i++) {
                list.add(matrix[i][right]);
            }
            right--;

            // 3. Traverse bottom row: Right to Left
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                list.add(matrix[bottom][i]);
                }
                bottom--;
            }

            // 4. Traverse left column: Bottom to Top
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    list.add(matrix[i][left]);
                }
                left++;
            }
        }

        System.out.println("Spiral Order: " + list);
    }
}

