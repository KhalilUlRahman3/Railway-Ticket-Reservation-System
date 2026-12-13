package railway;

import java.util.ArrayList;

public class Reservation {

    private ArrayList<Ticket> tickets = new ArrayList<>();

    public void bookTicket(Passenger passenger, Train train) {

        if (train.reserveSeat()) {
            Ticket ticket = new Ticket(passenger, train);
            tickets.add(ticket);

            System.out.println("Booking successful!");
            ticket.displayTicket();

        } else {
            System.out.println("Sorry! No seats available.");
        }
    }

    public void cancelTicket(int ticketId) {

        for (Ticket ticket : tickets) {

            if (ticket.getTicketId() == ticketId) {

                ticket.getTrain().releaseSeat();
                tickets.remove(ticket);

                System.out.println("Ticket cancelled successfully!");
                return;
            }
        }

        System.out.println("Ticket not found!");
    }

    public void displayTickets() {

        if (tickets.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }

        for (Ticket ticket : tickets) {
            ticket.displayTicket();
        }
    }
}
