package Day3;
/*10. Combined Access Rights Checker (View, Edit, Delete)
Scenario
At ArchiveVault, compact numeric permission masks encode three rights inside one single number: 1 = View, 2 = Edit, and 4 = Delete. For example, permission code 5 combines View (1) and Delete (4).
Test permission code 5 against each right independently using paired number-flag checks and print Yes/No beside each right.
1. Flag Weights: View = 1, Edit = 2, Delete = 4.
2. Separate Checks: Report Yes or No for View, Edit, and Delete independently.
Problem Requirement
Decode numeric permission flags (1=View, 2=Edit, 4=Delete) using paired number-flag checks.
Sample Input


Permission Code: 5
Sample Output


Code 5 -> View: Yes | Edit: No | Delete: Yes */
import java.util.*;
public class accessrightschecker {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int code = sc.nextInt();

        String delete = "No";
        String edit = "No";
        String view = "No";
        //check if user given value greater than 4 if yes than subtract the user given value from 4 and save it in the same variable
        if (code >= 4) {
            delete = "Yes";
            code = code - 4;
        }
        //now check the new updated value is greater than 2 or not if yes then subtract it again and store 
        if (code >= 2) {
            edit = "Yes";
            code = code - 2;
        }
        //now check the same for greater than 1 if yes then store
        if (code >= 1) {
            view = "Yes";
            code = code - 1;
        }

        System.out.println("View: " + view + " | Edit: " + edit + " | Delete: " + delete);
    }
}
