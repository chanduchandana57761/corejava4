import java.util.Scanner;

public class ElectricityConsumptionAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double total = 0;
        double highest = -1;
        int highestMonth = 1;

        for (int month = 1; month <= 6; month++) {
            System.out.print("Enter units for month " + month + ": ");
            double units = sc.nextDouble();
            total += units;
            if (units > highest) {
                highest = units;
                highestMonth = month;
            }
        }

        System.out.println("Total consumption: " + total + " units");
        System.out.println("Average consumption: " + (total / 6) + " units");
        System.out.println("Highest consumption: Month " + highestMonth + " (" + highest + " units)");
        sc.close();
    }
}
