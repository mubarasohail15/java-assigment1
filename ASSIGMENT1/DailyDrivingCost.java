import java.util.Scanner;

public class DailyDrivingCost {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total miles driven per day: ");
        double miles = sc.nextDouble();

        System.out.print("Enter cost per gallon of fuel (Rs): ");
        double costPerGallon = sc.nextDouble();

        System.out.print("Enter average miles per gallon: ");
        double mpg = sc.nextDouble();

        System.out.print("Enter parking fees per day (Rs): ");
        double parking = sc.nextDouble();

        System.out.print("Enter tolls per day (Rs): ");
        double tolls = sc.nextDouble();

        double fuelCost = (miles / mpg) * costPerGallon;
        double totalCost = fuelCost + parking + tolls;

        System.out.printf("Total daily driving cost: Rs. %.2f%n", totalCost);
        sc.close();
    }
}


