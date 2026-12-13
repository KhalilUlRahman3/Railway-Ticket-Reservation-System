package railway;

import java.util.ArrayList;

public class RailwaySystem {

    private ArrayList<Train> trains = new ArrayList<>();
    private Reservation reservation = new Reservation();

    public RailwaySystem() {

        trains.add(new Train(
                101, "Green Line",
                "Karachi", "Lahore", 50, 5000
        ));

        trains.add(new Train(
                102, "Tezgam",
                "Karachi", "Rawalpindi", 40, 4500
        ));

        trains.add(new Train(
                103, "Karakoram Express",
                "Lahore", "Karachi", 60, 4000
        ));
    }

    public void displayTrains() {
        System.out.println("\n===== AVAILABLE TRAINS =====");

        for (Train train : trains) {
            train.displayTrain();
        }
    }

    public void searchTrains(String source, String destination) {

        boolean found = false;

        for (Train train : trains) {

            if (train.getSource().equalsIgnoreCase(source)
                    && train.getDestination()
                    .equalsIgnoreCase(destination)) {

                train.displayTrain();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching trains found.");
        }
    }

    public void bookTicket(int trainId, Passenger passenger) {

        for (Train train : trains) {

            if (train.getTrainId() == trainId) {
                reservation.bookTicket(passenger, train);
                return;
            }
        }

        System.out.println("Train not found!");
    }

    public void cancelTicket(int ticketId) {
        reservation.cancelTicket(ticketId);
    }

    public void displayReservations() {
        reservation.displayTickets();
    }
}