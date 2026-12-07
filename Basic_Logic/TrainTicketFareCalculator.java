import java.util.Scanner;

public class TrainTicketFareCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter passenger age: ");
        int age = sc.nextInt();
        System.out.print("Enter distance in km: ");
        double distance = sc.nextDouble();
        System.out.print("Enter class (1-General, 2-Sleeper, 3-AC): ");
        int choice = sc.nextInt();

        double rate;
        switch (choice) {
            case 1: rate = 0.50; break;
            case 2: rate = 1.20; break;
            case 3: rate = 2.50; break;
            default: rate = -1;
        }

        if (age < 0 || distance <= 0 || rate < 0) {
            System.out.println("Invalid input.");
        } else {
            double fare = distance * rate;
            if (age < 5) {
                fare = 0;
            } else if (age >= 60) {
                fare *= 0.60;
            }
            System.out.println("Ticket fare: Rs." + fare);
        }
        sc.close();
    }
}
