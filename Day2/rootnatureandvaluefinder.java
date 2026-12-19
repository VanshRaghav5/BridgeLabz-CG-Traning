package Day2;
/*Quadratic Equation Roots Nature and Value Finder
        Scenario
        Engineering tutor Kabir checks quick quadratic test problems of the form ax^2 + bx + c = 0 (like a=1, b=-5, c=6). Computing the discriminant (bb - 4a*c) immediately tells whether two distinct real roots exist (> 0), one repeated real root exists (== 0), or no real roots exist (< 0).
        Compute and print the discriminant, root nature, and exact real roots to two decimal places when available.
        Discriminant: D = bb - 4a*c (with a != 0).
        Cases: D > 0 prints two roots; D == 0 prints one repeated root; D < 0 prints 'Complex (No Real Roots)'.
        Problem Requirement
        Classify the roots of a quadratic equation using its discriminant and display real root values when they exist.
        Sample Input
        Coefficients: a = 1, b = -5, c = 6
        Sample Output
        Discriminant: 1.00 | Nature: Two Real Roots Root 1: 3.00 | Root 2: 2.00 */
import java.util.*;
        public class rootnatureandvaluefinder{
            public static void main(String[] args){
                Scanner sc=new Scanner(System.in);
                //Take user input
                double a =sc.nextDouble();
                double b=sc.nextDouble();
                double c=sc.nextDouble();
                //check if value of a is 0 or not if yes then quadratic equation cannot be formed
                if(a==0){
                    System.out.println("Not a quadratic equation");
                    return;
                }
                //calcualte discriminant using formula bb-4ac
                double d=(b*b)-(4*a*c);
               //check if discriminant have 2 roots, 1 repeating root or no real roots
                if(d>0){
                    //if 2 roots then find both roots using the formula
                    double root1=((-b+Math.sqrt(d))/(2*a));
                    double root2=((-b-Math.sqrt(d))/(2*a));
                    System.out.printf("Discriminant: %.2f | Nature: Two Real Roots Root Root 1: %.2f%n | Root 2: %.2f%n", d,root1,root2);
                }
                else if(d==0){
                    //if 1 root find it using the given formula
                    double root=(-b/(2*a));
                    System.out.printf("Discriminant: %.2f | Nature: One Repeated Root Root: %.2f%n", d,root);
                }
                else{
                    System.out.printf("Discriminant: %.2fn | Nature: Complex (No Real Roots)" ,d);
                }
            }
        }