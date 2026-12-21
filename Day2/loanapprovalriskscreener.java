package Day2;
/*Three-Factor Loan Approval Risk Tier Screener
        Scenario
        At ApexCredit Bank, credit officers review three applicant numbers before quoting interest rates: credit score (0-900), annual income, and monthly debt-to-income percentage. Approval rules: score < 600 is Rejected; score 600-749 with debt <= 35% and income >= Rs 400000 is 'Approved (Standard 11.5%)'; score >= 750 with debt <= 40% is 'Approved (Prime 9.0%)'; all other combinations require 'Manual Review'.
        Screen an applicant with score 780, income Rs 900000, and debt ratio 32%.
        Priority Screening: Reject < 600 first; check Prime >= 750 with debt <= 40%; check Standard 600-749 with debt <= 35% and income >= 400000; else Manual Review.
        Verdict: Print full decision label.
        Problem Requirement
        Classify a loan application into Prime, Standard, Manual Review, or Rejected using three financial measures.
        Sample Input
        Credit Score: 780 | Annual Income: Rs 900000 | Debt Ratio: 32%
        Sample Output
        Loan Decision: Approved (Prime 9.0%) */

import java.util.*;
public class loanapprovalriskscreener {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        //Take use input 
        System.out.println("Enter your Score: ");
        int score=sc.nextInt();
        System.out.println("Enter your Income: ");
        int income=sc.nextInt();
        System.out.println("Enter your Debt Ratio: ");
        Double debt=sc.nextDouble();
        //check score one given conditions and decide for rejection approval on prime 9.0% and standard 11.5% or manual review is required
        String decision=(score<600)?"Loan Decision: Rejected":(score>=750 && debt<=40)?"Loan Decision: Approved (Prime 9.0%)":(score>=600 && score <=749 && debt<=35 && income>=400000)?"Loan Decision: Approved (Standard 11.5%)":"Loan Decision: Manual Review Required";
        System.out.println(decision);
    }
}
