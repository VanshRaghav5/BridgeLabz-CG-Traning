package Day5;
/*16. Grid 90-Degree Clockwise Floor Plan Rotator
Scenario
Architect Diya rotates a 3-by-3 floor-plan grid ([[1,2,3],[4,5,6],[7,8,9]]) exactly 90 degrees clockwise so the top entrance faces right instead.
Swap row and column positions, then reverse every row left-to-right to achieve the crisp 90-degree clockwise rotation in place.
Two-Step Rotation: First flip across main diagonal, then reverse each row left to right.
Print: Display all 3 rotated rows.
Problem Requirement
Rotate a 3-by-3 square grid 90 degrees clockwise in place and print the rotated rows.
Sample Input


Original: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Sample Output


Rotated 90 Clockwise:
[7, 4, 1]
[8, 5, 2]
[9, 6, 3] */
import java.util.*;
public class clockwisefloorplanrotator {
    //create a non static method to keep the modularity of the code
    public void rotateclockwise(int[][] org,int row,int col){
        //transpose the matrix first
        for(int r=0;r<row;r++){  //loop for row starts from 0 
            for(int c=r+1;c<col;c++){  //loop for column starts from r+1 because if we start it from 0 it will transpose the matrix twice
                int temp=org[r][c];
                org[r][c]=org[c][r];
                org[c][r]=temp;
            }
        }
        //Reverse each row 
        for(int r=0;r<row;r++){
            int left=0;
            int right=col-1;
            while(left<right){
            int temp=org[r][left];
            org[r][left]=org[r][right];
            org[r][right]=temp;
            left++;
            right--;
            }
        }
    }
    public static void main(String[] args){
        //use scanner class to take user input
        Scanner sc=new Scanner(System.in);
        //dynamic user input to take row and col inputs 
        System.out.println("Enter the number of rows: ");
        int row=sc.nextInt();
        System.out.println("Enter the number of columns:");
        int col=sc.nextInt();
        //create a 2d array to store row and col into one single array
        int [][]org=new int[row][col];
        //take user input values into the 2d array
        System.out.println("Input Values");
        for(int r=0;r<row;r++){
            for(int c=0;c<col;c++){
                org[r][c]=sc.nextInt();
            }
        }
        System.out.println("Input Grid: ");
         for(int r=0;r<row;r++){
            System.out.println(Arrays.toString(org[r]));
        }
        clockwisefloorplanrotator rotate=new clockwisefloorplanrotator();
        rotate.rotateclockwise(org,row,col);
        System.out.println("Rotated 90 Clockwise");
        for(int r=0;r<row;r++){
            System.out.println(Arrays.toString(org[r]));
        }
    }
    
    
}
