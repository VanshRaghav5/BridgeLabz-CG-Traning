package Day3;
/*11. University Ending Score & Honors Standing Converter
Scenario
At Meridian Institute, ending standing combines 3 numeric subject marks (out of 100) into a percentage, converts percentage to a 10-point score (percentage / 10.0), and checks honors: >= 8.5 earns 'First Division with Distinction' (only if every single subject mark is >= 50), >= 6.0 earns 'First Division', >= 4.0 earns 'Pass', and below 4.0 (or any subject < 40) earns 'Fail'.
Evaluate subject marks 92, 88, and 90 and display percentage, 10-point score, and ending standing.
1. Subject Floor: Any subject strictly below 40 forces 'Fail' regardless of average.
2. Honors Floor: Distinction requires 10-point score >= 8.5 AND every subject >= 50.
Problem Requirement
Convert 3 subject marks to percentage, 10-point score, and academic standing obeying subject floors.
Sample Input


Marks: 92, 88, 90
Sample Output


Percentage: 90.00% | Score: 9.00/10 | Standing: First Division with Distinction */
import java.util.*;
public class endingscorehonorstandingconverter {
    public static void main(){
        Scanner sc=new Scanner(System.in);
        //take user input
        int m1=sc.nextInt();
        int m2=sc.nextInt();
        int m3=sc.nextInt();
        //check percentage by taking out average or marks
        double average=(m1+m2+m3)/3;
        //convert it into cgpa by multiplying it by 10
        double pointscore=average/10;
        String standing;
        //check for marks<40 if yes direct fail otherwise check for all honour conditions
        if(m1<40 || m2<40 || m3<40){
          standing="Fail";  
        }
         standing= (pointscore>=8.5 && m1>=50 && m2>=50 && m3>=50)?"First Division with Distinction":pointscore>=6.0?"First Dvision":pointscore>=4.0?"Pass":"Fail";
         System.out.printf("Percentage: %.2f%%  | Score: %.2f /10 | Standing: %s", average,pointscore,standing);
    }
}
