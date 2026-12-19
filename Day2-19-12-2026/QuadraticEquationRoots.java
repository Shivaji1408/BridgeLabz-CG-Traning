// 6. Quadratic Equation Roots Nature and Value Finder
// Scenario
// Engineering tutor Kabir checks quick quadratic test problems of the form ax^2 + bx + c = 0 (like a=1, b=-5, c=6). Computing the discriminant (bb - 4a*c) immediately tells whether two distinct real roots exist (> 0), one repeated real root exists (== 0), or no real roots exist (< 0).
// Compute and print the discriminant, root nature, and exact real roots to two decimal places when available.
// Discriminant: D = bb - 4a*c (with a != 0).
// Cases: D > 0 prints two roots; D == 0 prints one repeated root; D < 0 prints 'Complex (No Real Roots)'.
// Problem Requirement
// Classify the roots of a quadratic equation using its discriminant and display real root values when they exist.
// Sample Input
// Coefficients: a = 1, b = -5, c = 6
// Sample Output
// Discriminant: 1.00 | Nature: Two Real Roots Root 1: 3.00 | Root 2: 2.00

public class QuadraticEquationRoots{
    public static int findDiscriminant(int a, int b, int c){
        return ((b*b) - (4*a*c));
    }

    public static String checkDiscriminant(int discriminant){
        if(discriminant > 0){
            return "Nature : Two Real Roots";
        }else if(discriminant == 0){
            return "Nature : One Repeated Root";
        }else{
            return "Nature : Complex (No Real Root Exist)";
        }
    }

    public static double[] findRoots(int a, int b, int discriminant){
        double[] roots = new double[2];
        roots[0] =  ((-b) + Math.sqrt(discriminant))/(2*a);
        roots[1] =  ((-b) - Math.sqrt(discriminant))/(2*a);
        return roots;
    }
    public static void main(String args[]){
        int a = 1;
        int b = -5;
        int c = 6;
        int discriminant = findDiscriminant(a,b,c);
        double[] roots = findRoots(a,b,discriminant);
        System.out.println("Discriminant : "+discriminant);
        System.out.println(checkDiscriminant(discriminant));
        System.out.println("Root1 : "+ roots[0]);
        System.out.println("Root2 : "+ roots[1]);
    }
}