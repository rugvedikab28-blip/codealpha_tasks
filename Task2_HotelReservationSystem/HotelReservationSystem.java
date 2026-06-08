import java.util.*;
import java.io.*;

class Room {
    private int roomNumber;
    private String category;
    private double price;
    private boolean available;

    public Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.available = true;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean status) {
        available = status;
    }

    @Override
    public String toString() {
        return "Room No: " + roomNumber +
                " | Category: " + category +
                " | Price: ₹" + price +
                " | Available: " + (available ? "Yes" : "No");
    }
}

class Booking {
    private String customerName;
    private Room room;

    public Booking(String customerName, Room room) {
        this.customerName = customerName;
        this.room = room;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Room getRoom() {
        return room;
    }

    @Override
    public String toString() {
        return "Customer: " + customerName +
                " | Room No: " + room.getRoomNumber() +
                " | Category: " + room.getCategory() +
                " | Price: ₹" + room.getPrice();
    }
}

class Hotel {
    private ArrayList<Room> rooms = new ArrayList<>();
    private ArrayList<Booking> bookings = new ArrayList<>();

    public Hotel() {

        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));

        rooms.add(new Room(201, "Deluxe", 3000));
        rooms.add(new Room(202, "Deluxe", 3000));

        rooms.add(new Room(301, "Suite", 5000));
        rooms.add(new Room(302, "Suite", 5000));
    }

    public void showAvailableRooms() {

        System.out.println("\n===== AVAILABLE ROOMS =====");

        for (Room room : rooms) {
            if (room.isAvailable()) {
                System.out.println(room);
            }
        }
    }

    public void bookRoom(Scanner sc) {

        System.out.print("\nEnter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Room Number: ");
        int roomNo = sc.nextInt();
        sc.nextLine();

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNo &&
                    room.isAvailable()) {

                System.out.println("\nPayment Amount: ₹" +
                        room.getPrice());

                System.out.print("Proceed Payment? (yes/no): ");
                String payment = sc.nextLine();

                if (payment.equalsIgnoreCase("yes")) {

                    room.setAvailable(false);

                    Booking booking = new Booking(name, room);

                    bookings.add(booking);

                    saveBookingToFile(booking);

                    System.out.println(
                            "\nBooking Successful!");
                } else {
                    System.out.println(
                            "\nPayment Cancelled.");
                }
                return;
            }
        }

        System.out.println(
                "\nRoom not available.");
    }

    public void cancelBooking(Scanner sc) {

        System.out.print(
                "\nEnter Customer Name: ");

        String name = sc.nextLine();

        Iterator<Booking> iterator = bookings.iterator();

        while (iterator.hasNext()) {

            Booking booking = iterator.next();

            if (booking.getCustomerName()
                    .equalsIgnoreCase(name)) {

                booking.getRoom()
                        .setAvailable(true);

                iterator.remove();

                System.out.println(
                        "Booking Cancelled.");

                return;
            }
        }

        System.out.println(
                "Booking Not Found.");
    }

    public void viewBookings() {

        System.out.println(
                "\n===== BOOKING DETAILS =====");

        if (bookings.isEmpty()) {
            System.out.println(
                    "No Bookings Available.");
            return;
        }

        for (Booking booking : bookings) {
            System.out.println(booking);
        }
    }

    private void saveBookingToFile(
            Booking booking) {

        try {

            FileWriter fw = new FileWriter(
                    "bookings.txt", true);

            fw.write(
                    booking.toString() + "\n");

            fw.close();

        } catch (IOException e) {

            System.out.println(
                    "Error Saving Booking.");
        }
    }
}

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Hotel hotel = new Hotel();

        int choice;

        do {

            System.out.println(
                    "\n===== HOTEL RESERVATION SYSTEM =====");

            System.out.println(
                    "1. Search Available Rooms");

            System.out.println(
                    "2. Book Room");

            System.out.println(
                    "3. Cancel Reservation");

            System.out.println(
                    "4. View Booking Details");

            System.out.println(
                    "5. Exit");

            System.out.print(
                    "Enter Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    hotel.showAvailableRooms();
                    break;

                case 2:
                    hotel.bookRoom(sc);
                    break;

                case 3:
                    hotel.cancelBooking(sc);
                    break;

                case 4:
                    hotel.viewBookings();
                    break;

                case 5:
                    System.out.println(
                            "\nThank You!");
                    break;

                default:
                    System.out.println(
                            "\nInvalid Choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}