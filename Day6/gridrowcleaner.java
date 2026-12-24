package Day6;
/*20. Grid Row-Zero Cleaner (Without Chain Reaction)
Scenario
At GridLogic, a 3-by-3 status sheet ([[1,1,1],[1,0,1],[1,1,1]]) flags failed sectors using 0. Whenever a 0 appears, its entire row and entire column must turn to 0—careful not to turn the whole sheet into zeros accidentally while sweeping!
First record which rows and columns hold an original 0, then apply the zeroing cleanly in a second pass.
1. Two-Pass Rule: Record zero rows and zero columns separately before overwriting.
2. Print: Display all 3 updated rows.
Problem Requirement
Zero out every row and column containing an original 0 inside a 3-by-3 grid without cascading.
Sample Input


Grid: [[1, 1, 1], [1, 0, 1], [1, 1, 1]]
Sample Output


[1, 0, 1]
[0, 0, 0]
[1, 0, 1] */
import java.util.*;

/*
 * 6. Grid Row-Zero Cleaner (Without Chain Reaction)
 * Uses a two-pass approach with boolean marker arrays to zero out rows and columns
 * containing an original 0 without cascading.
 */
public class gridrowcleaner {

    // Non-static method following camelCase naming convention
    public void cleanZeroRowsAndCols(int[][] grid, int rows, int cols) {
        boolean[] zeroRow = new boolean[rows];
        boolean[] zeroCol = new boolean[cols];

        // Pass 1: Record which rows and columns contain an original 0
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 0) {
                    zeroRow[r] = true;
                    zeroCol[c] = true;
                }
            }
        }

        // Pass 2: Set cells to 0 if their row or column was flagged
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (zeroRow[r] || zeroCol[c]) {
                    grid[r][c] = 0;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] grid = new int[rows][cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c] = sc.nextInt();
            }
        }

        gridrowcleaner cleaner = new gridrowcleaner();
        cleaner.cleanZeroRowsAndCols(grid, rows, cols);

        for (int r = 0; r < rows; r++) {
            System.out.println(Arrays.toString(grid[r]));
        }

    }
}
