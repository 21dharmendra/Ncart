import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CityTracker tracker = new CityTracker();

        System.out.print("Enter number of cities: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume the remainder of the number line.

        for (int i = 0; i < n; i++) {
            System.out.print("Enter city name: ");
            String city = scanner.nextLine();
            if (tracker.addCity(city)) {
                System.out.println("City added");
            } else {
                System.out.println("Duplicate city");
            }
        }

        System.out.println("Total Unique Cities: " + tracker.getCityCount());
        scanner.close();
    }
}
