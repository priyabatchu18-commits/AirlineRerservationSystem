import java.util.ArrayList;
import java.util.Scanner;

public class AirlineSystem {

    ArrayList<Flight> flights = new ArrayList<>();
    ArrayList<Booking> bookings = new ArrayList<>();

    Scanner sc = new Scanner(System.in);


    public AirlineSystem() {

        // Adding sample flights

        flights.add(new Flight(
                "AI101",
                "Hyderabad",
                "Delhi",
                4500,
                50
        ));

        flights.add(new Flight(
                "AI202",
                "Bangalore",
                "Mumbai",
                3500,
                40
        ));

        flights.add(new Flight(
                "AI303",
                "Chennai",
                "Kolkata",
                5000,
                30
        ));

    }


    public void start() {

        while(true) {

            System.out.println("\n===== Airline Reservation System =====");

            System.out.println("1. View Flights");
            System.out.println("2. Search Flight");
            System.out.println("3. Book Ticket");
            System.out.println("4. View Booking");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();


            switch(choice) {


                case 1:
                    displayFlights();
                    break;


                case 2:
                    searchFlight();
                    break;


                case 3:
                    bookTicket();
                    break;


                case 4:
                    viewBooking();
                    break;


                case 5:
                    System.out.println("Thank you!");
                    return;


                default:
                    System.out.println("Invalid Choice");

            }

        }

    }



    public void displayFlights() {

        System.out.println("\nAvailable Flights:");

        for(Flight f : flights) {

            f.displayFlight();

        }

    }



    public void searchFlight() {

        System.out.print("Enter source: ");
        String source = sc.next();


        System.out.print("Enter destination: ");
        String destination = sc.next();



        boolean found = false;


        for(Flight f : flights) {

            if(f.source.equalsIgnoreCase(source)
                    &&
               f.destination.equalsIgnoreCase(destination)) {


                f.displayFlight();

                found = true;

            }

        }


        if(!found) {

            System.out.println("No flights found");

        }

    }



    public void bookTicket() {


        System.out.print("Enter flight number: ");

        String number = sc.next();



        Flight selectedFlight = null;


        for(Flight f : flights) {


            if(f.flightNumber.equalsIgnoreCase(number)) {

                selectedFlight = f;
                break;

            }

        }



        if(selectedFlight == null) {

            System.out.println("Flight not found");
            return;

        }



        if(selectedFlight.availableSeats == 0) {

            System.out.println("No seats available");
            return;

        }



        sc.nextLine();


        System.out.print("Enter passenger name: ");
        String name = sc.nextLine();


        System.out.print("Enter age: ");
        int age = sc.nextInt();


        System.out.print("Enter phone: ");
        String phone = sc.next();



        Passenger passenger =
                new Passenger(name, age, phone);



        int seat =
                selectedFlight.availableSeats;



        selectedFlight.availableSeats--;



        Booking booking =
                new Booking(
                        bookings.size()+1,
                        passenger,
                        selectedFlight,
                        seat
                );



        bookings.add(booking);



        System.out.println("Ticket Booked Successfully!");

        System.out.println("Your Booking ID: "
                + booking.bookingId);


    }



    public void viewBooking() {


        System.out.print("Enter booking ID: ");

        int id = sc.nextInt();


        boolean found = false;


        for(Booking b : bookings) {


            if(b.bookingId == id) {

                b.displayBooking();

                found = true;

            }

        }


        if(!found) {

            System.out.println("Booking not found");

        }


    }

}