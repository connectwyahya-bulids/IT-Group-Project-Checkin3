import java.util.Scanner;

public class RideShareBuddy {

    // Display the rides that have available seats
    public static void displayAvailableRides(
            String[] driverNames,
            String[] routes,
            int[] rideCapacities,
            int[] currentPassengers) {

        System.out.println("\n===== AVAILABLE CARPOOLS =====");

        boolean foundRide = false;

        for (int i = 0; i < driverNames.length; i++) {

            if (currentPassengers[i] < rideCapacities[i]) {

                System.out.println("\nRide #" + (i + 1));
                System.out.println("Driver: " + driverNames[i]);
                System.out.println("Route: " + routes[i]);
                System.out.println("Available Seats: "
                        + (rideCapacities[i] - currentPassengers[i]));
                System.out.println("Passengers: "
                        + currentPassengers[i] + "/" + rideCapacities[i]);

                foundRide = true;
            }
        }

        if (!foundRide) {
            System.out.println("Sorry, there are no available rides.");
        }
    }

    // Allow the person to join a ride
    public static int joinRide(
            Scanner input,
            String[] driverNames,
            String[] routes,
            int[] rideCapacities,
            int[] currentPassengers,
            boolean[] userJoined,
            int points) {

        displayAvailableRides(driverNames, routes,
                rideCapacities, currentPassengers);

        System.out.print("\nEnter the ride number you want to join: ");
        int rideNumber = input.nextInt();

        int index = rideNumber - 1;

        if (index < 0 || index >= driverNames.length) {
            System.out.println("Invalid ride number.");
        }
        else if (currentPassengers[index] >= rideCapacities[index]) {
            System.out.println("Sorry, this ride is full.");
        }
        else if (userJoined[index]) {
            System.out.println("You have already joined this ride.");
        }
        else {
            currentPassengers[index]++;
            userJoined[index] = true;
            points += 10;

            System.out.println("\nSuccessfully joined the ride!");
            System.out.println("Driver: " + driverNames[index]);
            System.out.println("Route: " + routes[index]);
            System.out.println("You earned 10 Green Points!");
            System.out.println("Current Passengers: "
                    + currentPassengers[index]);
        }

        return points;
    }

    // Display an Eco Alert about the most active ride
    public static void showEcoAlerts(
            String[] driverNames,
            String[] routes,
            int[] currentPassengers) {

        System.out.println("\n===== ECO ALERTS =====");

        int mostActive = 0;

        for (int i = 1; i < currentPassengers.length; i++) {

            if (currentPassengers[i] > currentPassengers[mostActive]) {
                mostActive = i;
            }
        }

        if (currentPassengers[mostActive] == 0) {
            System.out.println("No rides have passengers yet.");
        }
        else {
            System.out.println("Most Popular Ride!");
            System.out.println("Driver: " + driverNames[mostActive]);
            System.out.println("Route: " + routes[mostActive]);
            System.out.println("Passengers: "
                    + currentPassengers[mostActive]);

            System.out.println("Great job choosing sustainable transportation!");
        }
    }

    // Display the user's personal ride summary
    public static void personalSummary(
            String[] driverNames,
            String[] routes,
            double[] carbonSaved,
            boolean[] userJoined,
            int points) {

        System.out.println("\n===== PERSONAL RIDE SUMMARY =====");

        int joinedCount = 0;
        double totalCarbonSaved = 0;

        for (int i = 0; i < userJoined.length; i++) {

            if (userJoined[i]) {

                System.out.println("\nDriver: " + driverNames[i]);
                System.out.println("Route: " + routes[i]);
                System.out.println("Estimated CO2 Saved: "
                        + carbonSaved[i] + " kg");

                totalCarbonSaved += carbonSaved[i];
                joinedCount++;
            }
        }

        if (joinedCount == 0) {
            System.out.println("You have not joined any rides yet.");
        }

        System.out.println("\nTotal Rides Joined: " + joinedCount);
        System.out.println("Total Estimated CO2 Saved: "
                + totalCarbonSaved + " kg");
        System.out.println("Total Green Points: " + points);
    }

    // Main method
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("       RIDESHARE BUDDY");
        System.out.println("       Mason GreenMove");
        System.out.println("================================");

        // Ask how many rides the user wants to create
        System.out.print("\nHow many rides would you like to create? ");
        int numberOfRides = input.nextInt();

        while (numberOfRides <= 0) {
            System.out.print("Please enter a number greater than 0: ");
            numberOfRides = input.nextInt();
        }

        // Create parallel arrays based on user input
        String[] driverNames = new String[numberOfRides];
        String[] routes = new String[numberOfRides];
        int[] rideCapacities = new int[numberOfRides];
        int[] currentPassengers = new int[numberOfRides];
        double[] carbonSaved = new double[numberOfRides];
        boolean[] userJoined = new boolean[numberOfRides];

        // Collect information for each ride
        for (int i = 0; i < numberOfRides; i++) {

            System.out.println("\nEnter information for Ride #" + (i + 1));

            System.out.print("Driver Name: ");
            driverNames[i] = input.next();

            input.nextLine();

            System.out.print("Route: ");
            routes[i] = input.nextLine();

            System.out.print("Carpool Capacity: ");
            rideCapacities[i] = input.nextInt();

            while (rideCapacities[i] <= 0) {
                System.out.print("Capacity must be greater than 0: ");
                rideCapacities[i] = input.nextInt();
            }

            System.out.print("Estimated CO2 Saved per Ride (kg): ");
            carbonSaved[i] = input.nextDouble();

            while (carbonSaved[i] < 0) {
                System.out.print("Please enter a non-negative amount: ");
                carbonSaved[i] = input.nextDouble();
            }

            // Initialize passenger count
            currentPassengers[i] = 0;
            userJoined[i] = false;
        }

        int points = 0;
        int choice;

        // Main program menu
        do {

            System.out.println("\n================================");
            System.out.println("          MAIN MENU");
            System.out.println("================================");
            System.out.println("1. View Available Rides");
            System.out.println("2. Join a Ride");
            System.out.println("3. View Eco Alerts");
            System.out.println("4. View Personal Summary");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            switch (choice) {

                case 1:
                    displayAvailableRides(driverNames, routes,
                            rideCapacities, currentPassengers);
                    break;

                case 2:
                    points = joinRide(input, driverNames, routes,
                            rideCapacities, currentPassengers,
                            userJoined, points);
                    break;

                case 3:
                    showEcoAlerts(driverNames, routes,
                            currentPassengers);
                    break;

                case 4:
                    personalSummary(driverNames, routes,
                            carbonSaved, userJoined, points);
                    break;

                case 5:
                    System.out.println("\nThank you for using RideShare Buddy!");
                    System.out.println("Together, we can make commuting greener!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 5);

        input.close();
    }
}
