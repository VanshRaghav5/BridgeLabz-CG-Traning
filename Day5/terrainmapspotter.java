package Day5;
/*17. Terrain Map Saddle-Point Lookout Spotter
Scenario
Hiker Arjun searches a 3-by-3 elevation grid ([[3,7,8],[9,11,13],[15,16,17]]) for a special saddle lookout—a point that is strictly the lowest elevation in its own row AND simultaneously the highest elevation in its own column.
Check each row's minimum value and verify whether that exact cell is also the maximum in its column.
1. Dual Condition: Cell must be minimum in its row and maximum in its column.
2. Output: Print the value and 1-based row/column position.
Problem Requirement
Find the saddle point (row minimum and column maximum) inside a 3-by-3 elevation grid.
Sample Input


Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
Sample Output



Saddle Point: 15 at (Row 3, Col 1) */
import java.util.*;
public class terrainmapspotter {
    //using non static function to keep program modular
    public void spotter(int[][]grid,int row,int col){
        //use a variable found to check if the spotter has been found or not
            boolean found=false;
            for(int r=0;r<row;r++){
            int rowmin=grid[r][0];
            int colindex=0;
            for(int c=0;c>row;c++){
                if(grid[r][c]<rowmin){
                    rowmin=grid[r][c];
                    colindex=c;
                }
            }
        
        boolean iscolmax=true;
            for(int c=0;c<col;c++){
                if(grid[c][colindex]>rowmin){
                    iscolmax=false;
                    break;
                }
                
            }
            if(iscolmax){
                System.out.printf("Saddle Point: %d at (Row %d, Col %d)", rowmin, r+1, colindex+1);
                found=true;
            }
        }
        if(!found){
            System.out.println("No Spotter found");
        }
                

            
    }
    public static void main(String[] args){
        //use scanner class to take user input
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of rows: ");
        int row=sc.nextInt();
        System.out.println("Enter number of columns: ");
        int col=sc.nextInt();
        //store the row and col into a 2d array
        int[][] grid=new int[row][col];
        System.out.println("Enter Grid Elements: ");
        for(int r=0;r<row;r++){
            for(int c=0;c<col;c++){
                grid[r][c]=sc.nextInt();
            }
        }
        //print input grid for better understanding
        System.out.println("Your input Grid: ");
        for(int i=0;i<row;i++){
            System.out.println(Arrays.toString(grid[i]));
        }
        //Create class object to run the non static function spotter
        terrainmapspotter spot=new terrainmapspotter();
        //invoke the instance method spotter in the spot object by passing required arguments
        spot.spotter(grid,row,col);
    }
}
