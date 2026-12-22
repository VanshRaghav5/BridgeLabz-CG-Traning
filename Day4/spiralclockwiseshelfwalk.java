package Day4;
/*13. Spiral Clockwise 3x3 Warehouse Shelf Walk
Scenario
Inside a 3-by-3 square shelf grid ([[1,2,3],[4,5,6],[7,8,9]]), inventory drone Zippy inspects every bin strictly along a clockwise inward spiral—top row left-to-right, right column top-to-bottom, bottom row right-to-left, left column bottom-to-top, then the center cell.
Track top, bottom, left, and right boundaries narrowing inward until every cell has been visited once.
1. Boundary Shrink: Sweep top row (top++), right col (right--), bottom row (bottom--), left col (left++).
2. Output: Print all 9 visited bin numbers in spiral order.
Problem Requirement
Visit and print every cell of a 3-by-3 grid in clockwise inward spiral order.
Sample Input


3x3 Grid: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Sample Output


Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5] */
import java.util.*;

public class spiralclockwiseshelfwalk {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            // 1. Read the number of rows and columns
            System.out.print("Enter number of rows: ");
            int rows = sc.nextInt();
            System.out.print("Enter number of columns: ");
            int cols = sc.nextInt();

            // 2. Create the 2D grid and fill it using a nested for loop
            int[][] grid = new int[rows][cols];
            System.out.println("Enter the grid elements:");
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    grid[r][c] = sc.nextInt();
                }
            }

            // 3. Perform the clockwise spiral walk
            int top = 0, bottom = grid.length - 1;
            int left = 0, right = grid[0].length - 1;
            List<Integer> result = new ArrayList<>();

            while (top <= bottom && left <= right) {
                // Top row: left to right
                for (int col = left; col <= right; col++) {
                    result.add(grid[top][col]);
                }
                top++;

                // Right column: top to bottom
                for (int row = top; row <= bottom; row++) {
                    result.add(grid[row][right]);
                }
                right--;

                // Bottom row: right to left
                if (top <= bottom) {
                    for (int col = right; col >= left; col--) {
                        result.add(grid[bottom][col]);
                    }
                    bottom--;
                }

                // Left column: bottom to top
                if (left <= right) {
                    for (int row = bottom; row >= top; row--) {
                        result.add(grid[row][left]);
                    }
                    left++;
                }
            }

            // 4. Print the final spiral order
            System.out.println("Spiral Order: " + result);
        }
    }
}
