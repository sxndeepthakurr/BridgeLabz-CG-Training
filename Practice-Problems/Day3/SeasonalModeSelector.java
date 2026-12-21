import java.util.*;
public class SeasonalModeSelector {
    
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        char season='S';
        int temp=26;
        String mode;
        String seasonName;

        switch(season){
            case 'S':
                seasonName="Summer";
                if (temp > 28) {
                    mode = "High Cool";
                } else if (temp >= 23) {
                    mode = "Eco Cool";
                } else {
                    mode = "Fan Only";
                }
                break;
            case 'W':
                seasonName="Winter";
                if(temp < 16){
                    mode="High Heat";
                }
                else if(temp <= 22){
                    mode="Eco Heat";
                }
                else{
                    mode = "Fan Only";
                }
                break;
            default:
                System.out.println("Invalid Season");
                return;
        }

        System.out.println("Season: " + seasonName
                + " | Temp: " + temp + " C -> Mode: " + mode);
    }
}
