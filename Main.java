package railway;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Scanner input = new Scanner(System.in);
        RailwaySystem system = new RailwaySystem();

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println(" RAILWAY TICKET RESERVATION SYSTEM");
            System.out.println("================================");
            System.out.println("1. Display All Trains");
            System.out.println("2. Search Trains");
            System.out.println("3. Book Ticket");
            System.out.println("4. Cancel Ticket");
            System.out.println("5. View Reservations");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            while (!input.hasNextInt()) {
                System.out.print("Enter a valid number: ");
                input.nextLine();
            }

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    system.displayTrains();
                    break;

                case 2:
                    System.out.print("Enter Source: ");
                    String source = input.nextLine();

                    System.out.print("Enter Destination: ");
                    String destination = input.nextLine();

                    system.searchTrains(source, destination);
                    break;

                case 3:
                    System.out.print("Enter Passenger ID: ");
                    int id = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter Passenger Name: ");
                    String name = input.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = input.nextLine();

                    Passenger passenger =
                            new Passenger(id, name, phone);

                    System.out.print("Enter Train ID: ");
                    int trainId = input.nextInt();

                    system.bookTicket(trainId, passenger);
                    break;

                case 4:
                    System.out.print("Enter Ticket ID: ");
                    int ticketId = input.nextInt();

                    system.cancelTicket(ticketId);
                    break;

                case 5:
                    system.displayReservations();
                    break;

                case 6:
                    System.out.println("Thank you for using our system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        input.close();
    }
}
