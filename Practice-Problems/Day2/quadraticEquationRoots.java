import java.util.Scanner;

public class quadraticEquationRoots{

    public static void main(String[] args){

        Scanner sc= new Scanner(System.in);

        double a=1;
        double b=-5;
        double c=6;
        
        if(a == 0){
            System.out.println("Invalid Quadratic Equation");
            return;
        }
        double D=(b*b-(4*a*c));
        System.out.print("Discriminent :"+D);
        if(D > 0){
            double root1=(-b + Math.sqrt(D)) /(2*a);
            double root2 = (-b-Math.sqrt(D))/(2*a);
            System.out.println(" | Nature : Two Roots");
            System.out.println(root1+" "+root2);
        }
        else if(D == 0){
            double root = -b / (2 * a);
            System.out.println("  |  Nature : One repeated root");
            System.out.println(root);
        }
        else{
            System.out.println(" | Nature : Complex (No Real roots)");
        }

        sc.close();
    }
}