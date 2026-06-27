import java.util.*;

// Custom Exception
class InvalidBookingException extends Exception {
    InvalidBookingException(String msg) {
        super(msg);
    }
}

// Base Class3
class Flight {
    private int flightNo;
    private String source;
    private String destination;
    private int seats;

    Flight(int flightNo, String source, String destination, int seats) {
        this.flightNo = flightNo;
        this.source = source;
        this.destination = destination;
        this.seats = seats;
    }

    public int getFlightNo() {
        return flightNo;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public int getSeats() {
        return seats;
    }

    public void bookSeat() throws InvalidBookingException {
        if (seats <= 0) {
            throw new InvalidBookingException("No seats available!");
        }
        seats--;
    }

    public void display() {
        System.out.println("-------------------------------------");
        System.out.println("Flight No : " + flightNo);
        System.out.println("Source    : " + source);
        System.out.println("Destination: " + destination);
        System.out.println("Seats Left: " + seats);
    }
}

// Inheritance
class Passenger extends Flight {
    private String passengerName;

    Passenger(int flightNo, String source, String destination, int seats, String passengerName) {
        super(flightNo, source, destination, seats);
        this.passengerName = passengerName;
    }

    // Method Overriding
    @Override
    public void display() {
        super.display();
        System.out.println("Passenger : " + passengerName);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Flight> flights = new ArrayList<>();

        flights.add(new Flight(101, "Chennai", "Delhi", 5));
        flights.add(new Flight(102, "Bangalore", "Mumbai", 3));
        flights.add(new Flight(103, "Hyderabad", "Kolkata", 2));

        int choice;

        do {
            System.out.println("\n===== AIRPORT MANAGEMENT SYSTEM =====");
            System.out.println("1. Display Flights");
            System.out.println("2. Book Ticket");
            System.out.println("3. Passenger Details");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    for (Flight f : flights) {
                        f.display();
                    }
                    break;

                case 2:
                    try {
                        System.out.print("Enter Flight Number: ");
                        int no = sc.nextInt();

                        boolean found = false;

                        for (Flight f : flights) {
                            if (f.getFlightNo() == no) {

                                System.out.print("Enter Passenger Name: ");
                                sc.nextLine();
                                String name = sc.nextLine();

                                f.bookSeat();

                                System.out.println("Ticket Booked Successfully!");

                                Passenger p = new Passenger(
                                        f.getFlightNo(),
                                        f.getSource(),
                                        f.getDestination(),
                                        f.getSeats(),
                                        name);

                                p.display();

                                found = true;
                                break;
                            }
                        }

                        if (!found) {
                            throw new InvalidBookingException("Invalid Flight Number!");
                        }

                    } catch (InvalidBookingException e) {
                        System.out.println("Booking Error: " + e.getMessage());
                    } catch (InputMismatchException e) {
                        System.out.println("Please enter valid input.");
                        sc.nextLine();
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 3:
                    System.out.print("Enter Passenger Name: ");
                    sc.nextLine();
                    String pname = sc.nextLine();

                    Passenger passenger = new Passenger(
                            201,
                            "Chennai",
                            "Goa",
                            10,
                            pname);

                    passenger.display();
                    break;

                case 4:
                    System.out.println("Thank You...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}