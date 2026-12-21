import java.util.Scanner;

public class AccessRightsChecker {

    public static void main(String[] args){
    
    Scanner sc= new Scanner(System.in);

    int v=1;
    int e =2;
    int d=4;

    int code =5;

    String view=(code & v) != 0 ? "YES":"NO";
    String edit=(code & e) != 0 ? "YES":"NO";
    String delete=(code & d) != 0 ? "YES":"NO";

    System.out.println("Code " + code
                + " -> View: " + view
                + " | Edit: " + edit
                + " | Delete: " + delete);    
            
    }

}
