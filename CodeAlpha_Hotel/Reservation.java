public class Reservation {

    private String customerName;
    private Room room;

    public Reservation(String customerName, Room room) {
        this.customerName = customerName;
        this.room = room;
    }

    public void displayReservation() {

        System.out.println("\n===== Reservation Details =====");
        System.out.println("Customer Name : " + customerName);
        System.out.println("Room Number   : " + room.getRoomNumber());
        System.out.println("Room Type     : " + room.getRoomType());
        System.out.println("Price         : ₹" + room.getPrice());
    }
}