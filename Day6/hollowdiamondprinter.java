package Day6;

import java.util.Scanner;

/*23. Hollow Symmetrical Diamond Star Frame Printer
Scenario
Craft fair designer Maya stencils a neat 7-row symmetrical hollow diamond using '*' edges and blank inner spaces—widening from Row 1 to Row 4, then mirroring cleanly back down to Row 7.
Print the full upper and lower halves using nested spacing and border rules.
Symmetry: Half-height 4 builds 7 rows total (rows 1..4 up, 3..1 down).
Hollow Edges: Only outer star borders print '*' while inner cells stay spaces.
Problem Requirement
Print a 7-row hollow symmetrical star diamond using nested repetitions.
Sample Input
Half Height: 4 (Total 7 rows)
Sample Output
   *   * *  *   * *     *  *   *   * *    *
 */
public class hollowdiamondprinter {

    // Helper method to print a single row of the hollow diamond
    private void printRow(int row, int halfHeight) {
        // 1. Print leading spaces to center the row
        for (int s = 0; s < halfHeight - row; s++) {
            System.out.print(" ");
        }

        // 2. Print left border star
        System.out.print("*");

        // 3. For rows past the tip (row > 1), print hollow inner spaces and right border star
        if (row > 1) {
            int innerSpaces = 2 * row - 3;
            for (int s = 0; s < innerSpaces; s++) {
                System.out.print(" ");
            }
            System.out.print("*");
        }

        System.out.println();
    }

    // Non-static method following camelCase naming convention
    public void printHollowDiamond(int halfHeight) {
        if (halfHeight <= 0) {
            return;
        }

        // Upper half: rows 1 to halfHeight
        for (int row = 1; row <= halfHeight; row++) {
            printRow(row, halfHeight);
        }

        // Lower half: rows (halfHeight - 1) down to 1
        for (int row = halfHeight - 1; row >= 1; row--) {
            printRow(row, halfHeight);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int halfHeight = sc.nextInt();

        hollowdiamondprinter printer = new hollowdiamondprinter();
        printer.printHollowDiamond(halfHeight);

        sc.close();
    }
}