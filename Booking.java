public class Booking {

    int bookingId;
    Passenger passenger;
    Flight flight;
    int seatNumber;


    public Booking(int bookingId, Passenger passenger,
                   Flight flight, int seatNumber) {

        this.bookingId = bookingId;
        this.passenger = passenger;
        this.flight = flight;
        this.seatNumber = seatNumber;

    }


    public void displayBooking() {

        System.out.println("\n===== Booking Details =====");

        System.out.println("Booking ID: " + bookingId);

        passenger.displayPassenger();

        System.out.println("Flight Number: " + flight.flightNumber);
        System.out.println("From: " + flight.source);
        System.out.println("To: " + flight.destination);

        System.out.println("Seat Number: " + seatNumber);

        System.out.println("Price: " + flight.price);

        System.out.println("==========================");

    }

}