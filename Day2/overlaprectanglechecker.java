package Day2;
/*8. Warehouse Four-Corner Overlap Rectangle Checker
Scenario
At MegaBay Storage, floor planner Sanjay verifies whether two reserved rectangular floor zones overlap on the ground map. Zone 1 spans bottom-left (0,0) to top-right (5,5), while Zone 2 spans (3,3) to (8,8). Two rectangles fail to overlap only when one sits completely left, right, above, or below the other.
Check both zones and also report the overlapping area in square meters if they collide.
Overlap Area: Compute overlap width = min(x2, x4) - max(x1, x3) and height = min(y2, y4) - max(y1, y3).
Verdict: Overlap exists when width > 0 AND height > 0.
Problem Requirement
Detect whether two axis-aligned rectangles overlap and compute the overlap area.
Sample Input
Zone 1: (0,0) to (5,5) | Zone 2: (3,3) to (8,8)
Sample Output
Zones Overlap: Yes | Overlap Area: 4 sq.m */
import java.util.*;
public class overlaprectanglechecker {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        //take user input in seperate variable format
        // it can be done using array also but then we will have to keep track of the array index
        System.out.println("Enter the values of Zone 1: ");
        int x1=sc.nextInt();
        int y1=sc.nextInt();
        int x2=sc.nextInt();
        int y2=sc.nextInt();
        System.out.println("Enter the values of Zone 2: ");
        int x3=sc.nextInt();
        int y3=sc.nextInt();
        int x4=sc.nextInt();
        int y4=sc.nextInt();

        //take out width and height using the given formula min(x2,x4)-max(x1,x3) and min(y2,y4)-max(y1,y3)
        int width=Math.min(x2,x4)-Math.max(x1,x3);
        int height=Math.min(y2,y4)-Math.max(y1,y3);

        //check if overlap exists by checking width>0 and height>0
        if(width>0 && height>0){
            //compute area using width*height
            int area=width*height;
            System.out.println("Zone overlap: Yes | Overlap Area: "+area+" sq.m");
        }
        else{
            System.out.println("Zones overlap: No");
        }
    }
}
