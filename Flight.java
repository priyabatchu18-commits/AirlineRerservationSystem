public class Flight {

    String flightNumber;
    String source;
    String destination;
    double price;
    int availableSeats;


    public Flight(String flightNumber, String source,
                  String destination, double price,
                  int availableSeats) {

        this.flightNumber = flightNumber;
        this.source = source;
        this.destination = destination;
        this.price = price;
        this.availableSeats = availableSeats;

    }


    public void displayFlight() {

        System.out.println("Flight Number: " + flightNumber);
        System.out.println("From: " + source);
        System.out.println("To: " + destination);
        System.out.println("Price: " + price);
        System.out.println("Available Seats: " + availableSeats);
        System.out.println("-------------------------");

    }

}