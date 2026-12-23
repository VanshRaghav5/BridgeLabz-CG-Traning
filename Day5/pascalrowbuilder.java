package Day5;
/*4. Number Triangle Pascal Rows Builder (5 Rows)
Scenario
Math teacher Anita draws 5 symmetrical rows of Pascal's counting triangle on the chalkboard: Row 1 is [1], Row 2 is [1, 1], Row 3 is [1, 2, 1], and every inner entry equals the sum of the two entries directly above it.
Construct all 5 rows neatly and display each row.
1. Outer Edges: Every row starts and ends with 1.
2. Inner Rule: Entry (r, c) equals (r-1, c-1) plus (r-1, c).
Problem Requirement
Generate and print the first 5 rows of Pascal's number triangle.
Sample Input


Rows: 5
Sample Output


1
1 1
1 2 1
1 3 3 1
1 4 6 4 1 */
import java.util.*;
public class pascalrowbuilder {
    public void pascalbuilder(int rows){
        //create a 2d array to store values of row and column
        int [][] triangle=new int[rows][rows];
        //start 2 for loops one from 0<rows and other from 0<=r
        for(int r=0;r<rows;r++){
            for(int c=0;c<=r;c++){
                if(c==0 ||c==r){   //if the index is first or last then input value 1 in that index
                    triangle[r][c]=1;
                }
                else{  //otherwise use formula [r][c]=[r-1][c-1]+[r-1][c] to make the middle value the sum of last row's outer values
                    triangle[r][c]=triangle[r-1][c-1]+triangle[r-1][c];
                }
                System.out.print(triangle[r][c]+ " ");  //print the triangle withour newline space
            }
            System.out.println(); // move to next line 
        }
    }
    public static void main(){
        //take user input using scanner class
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of rows: ");
        int rows=sc.nextInt();
        //create class object
        pascalrowbuilder build=new pascalrowbuilder();
        //invoke the class mehtod pascalbuilder on object build
        build.pascalbuilder(rows);
    }
}
