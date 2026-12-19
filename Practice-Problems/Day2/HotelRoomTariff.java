import java.util.Scanner;
public class HotelRoomTariff {
    
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        char room = 'D';
        int nights = 3;

        boolean peakSeason=true;
        boolean weekend = true;
        boolean breakFast=true;

        double baseRate=0;

        switch(room){
            case 'S':
                baseRate=2500;
                break;

            case 'D':
                baseRate=4000;
                break;
            case 'U':
                baseRate=7000;
                break;
            default:
                System.out.println("Invalid room type");
                return;
        }

        if(peakSeason){
            baseRate=baseRate+(baseRate*0.25);
        }

        if(weekend){
            baseRate+=500;
            
        }

        if(breakFast){
            baseRate+=350;
        }

        double total=baseRate*nights;

        System.out.println("Nightly Rate :"+baseRate);

        System.out.println("3 Night total :"+total);

    }
}
