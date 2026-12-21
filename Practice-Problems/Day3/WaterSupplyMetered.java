
import java.util.Scanner;

class WaterSupplyMetered{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter water usage in kL: ");
        double usage = sc.nextDouble();

        double charge = 0;
        double rebate = 0;
        double levy = 0;
        double total;

        if (usage < 0) {
            System.out.println("Invalid water usage");
            return;
        }

        // Progressive slab calculation
        if (usage <= 20) {
            charge = usage * 15;
        }
        else if (usage <= 50) {
            charge = (20 * 15) + (usage - 20) * 28;
        }
        else {
            charge = (20 * 15) + (30 * 28)
                    + (usage - 50) * 42;
        }

        // Conservation rebate
        if (usage < 15) {
            rebate = 100;
        }

        // High usage levy
        if (usage > 60) {
            levy = charge * 0.12;
        }

        total = charge - rebate + levy;

        System.out.printf(
            "Usage Charge: Rs %.2f | Levy (12%%): Rs %.2f | Total: Rs %.2f",
            charge, levy, total
        );

        sc.close();
    }
}

