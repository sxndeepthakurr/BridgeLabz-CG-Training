
import java.util.Scanner;

class ParcelDelivery {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Fragile (Yes/No): ");
        boolean fragile = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Perishable (Yes/No): ");
        boolean perishable = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Express (Yes/No): ");
        boolean express = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Distance in km: ");
        int distance = sc.nextInt();

        if (distance < 0) {
            System.out.println("Invalid Distance");
            return;
        }

        int score = 0;

        // Add priority points
        if (fragile) {
            score += 40;
        }

        if (perishable) {
            score += 50;
        }

        if (express) {
            score += 30;
        }

        if (distance > 200) {
            score += 20;
        }

        // Determine priority tier
        String tier;

        if (score >= 80) {
            tier = "Tier-1 Urgent";
        }
        else if (score >= 40) {
            tier = "Tier-2 Fast";
        }
        else {
            tier = "Tier-3 Standard";
        }

        System.out.println(
            "Priority Score: " + score + " | Tier: " + tier
        );

        sc.close();
    }
}
