package railway;

public class Ticket {

    private static int nextTicketId = 1001;

    private int ticketId;
    private Passenger passenger;
    private Train train;

    public Ticket(Passenger passenger, Train train) {
        this.ticketId = nextTicketId++;
        this.passenger = passenger;
        this.train = train;
    }

    public int getTicketId() {
        return ticketId;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Train getTrain() {
        return train;
    }

    public void displayTicket() {
        System.out.println("\n===== RAILWAY TICKET =====");
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Passenger: " + passenger.getName());
        System.out.println("Phone: " + passenger.getPhone());
        System.out.println("Train: " + train.getTrainName());
        System.out.println("Route: " + train.getSource()
                + " to " + train.getDestination());
        System.out.println("Fare: Rs. " + train.getFare());
        System.out.println("==========================");
    }
}
