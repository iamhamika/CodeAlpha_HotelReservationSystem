import java.util.ArrayList;
import java.util.Scanner;

class Room {
    int roomNumber;
    String category;
    boolean isBooked;

    Room(int roomNumber, String category) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.isBooked = false;
    }
}

public class HotelReservationSystem {

    static ArrayList<Room> rooms = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Adding rooms
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Deluxe"));
        rooms.add(new Room(103, "Suite"));
        rooms.add(new Room(104, "Standard"));
        rooms.add(new Room(105, "Deluxe"));

        while (true) {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    viewRooms();
                    break;

                case 2:
                    bookRoom(sc);
                    break;

                case 3:
                    cancelReservation(sc);
                    break;

                case 4:
                    System.out.println("Thank you for using Hotel Reservation System.");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // View available rooms
    public static void viewRooms() {

        System.out.println("\nRoom Details:");

        for (Room room : rooms) {

            String status;

            if (room.isBooked) {
                status = "Booked";
            } else {
                status = "Available";
            }

            System.out.println(
                    "Room Number: " + room.roomNumber +
                    " | Category: " + room.category +
                    " | Status: " + status
            );
        }
    }

    // Book room
    public static void bookRoom(Scanner sc) {

        System.out.print("Enter Room Number to Book: ");
        int roomNo = sc.nextInt();

        for (Room room : rooms) {

            if (room.roomNumber == roomNo) {

                if (!room.isBooked) {

                    room.isBooked = true;

                    System.out.println("Room booked successfully!");
                    System.out.println("Payment Successful.");

                } else {
                    System.out.println("Room already booked!");
                }

                return;
            }
        }

        System.out.println("Room not found!");
    }

    // Cancel reservation
    public static void cancelReservation(Scanner sc) {

        System.out.print("Enter Room Number to Cancel Booking: ");
        int roomNo = sc.nextInt();

        for (Room room : rooms) {

            if (room.roomNumber == roomNo) {

                if (room.isBooked) {

                    room.isBooked = false;
                    System.out.println("Reservation cancelled successfully.");

                } else {
                    System.out.println("Room is not booked.");
                }

                return;
            }
        }

        System.out.println("Room not found!");
    }
}