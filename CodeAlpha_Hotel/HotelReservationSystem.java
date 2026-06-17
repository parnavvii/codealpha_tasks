import java.util.Scanner;

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Room[] rooms = {
                new Room(101, "Single", 1500),
                new Room(102, "Double", 2500),
                new Room(103, "Deluxe", 4000),
                new Room(104, "Suite", 6000)
        };

        Reservation reservation = null;

        int choice;

        do {

            System.out.println("\n========== HOTEL RESERVATION SYSTEM ==========");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Reservation");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("\nAvailable Rooms:");

                    for (Room room : rooms) {

                        if (!room.isBooked()) {

                            System.out.println(
                                    room.getRoomNumber() + " | "
                                            + room.getRoomType()
                                            + " | ₹" + room.getPrice());
                        }
                    }

                    break;

                case 2:

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Room Number: ");
                    int roomNo = sc.nextInt();

                    boolean found = false;

                    for (Room room : rooms) {

                        if (room.getRoomNumber() == roomNo && !room.isBooked()) {

                            room.bookRoom();

                            reservation = new Reservation(name, room);

                            System.out.println("Room Booked Successfully!");

                            found = true;
                            break;
                        }
                    }

                    if (!found)
                        System.out.println("Room not available.");

                    break;

                case 3:

                    System.out.print("Enter Room Number: ");
                    int cancel = sc.nextInt();

                    boolean cancelled = false;

                    for (Room room : rooms) {

                        if (room.getRoomNumber() == cancel && room.isBooked()) {

                            room.cancelBooking();

                            reservation = null;

                            System.out.println("Booking Cancelled.");

                            cancelled = true;

                            break;
                        }
                    }

                    if (!cancelled)
                        System.out.println("Booking not found.");

                    break;

                case 4:

                    if (reservation != null)
                        reservation.displayReservation();
                    else
                        System.out.println("No reservation found.");

                    break;

                case 5:

                    System.out.println("Thank you for using the Hotel Reservation System.");
                    break;

                default:

                    System.out.println("Invalid Choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}