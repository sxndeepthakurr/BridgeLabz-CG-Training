
public class TerrainMap{

    public static void main(String[] args) {

        int[][] matrix = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        int rows = matrix.length;
        int cols = matrix[0].length;

        boolean found = false;

        // Check every row
        for (int i = 0; i < rows; i++) {

            // Find minimum element in current row
            int min = matrix[i][0];
            int minCol = 0;

            for (int j = 1; j < cols; j++) {

                if (matrix[i][j] < min) {
                    min = matrix[i][j];
                    minCol = j;
                }
            }

            // Check whether this element is maximum in its column
            boolean isMax = true;

            for (int k = 0; k < rows; k++) {

                if (matrix[k][minCol] > min) {
                    isMax = false;
                    break;
                }
            }

            // If both conditions are satisfied
            if (isMax) {

                System.out.println(
                    "Saddle Point: " + min +
                    " at (Row " + (i + 1) +
                    ", Col " + (minCol + 1) + ")"
                );

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point Found");
        }
    }
}


