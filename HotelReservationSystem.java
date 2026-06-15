import java.util.Scanner;

public class HotelReservationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int availableRooms = 10;
        int bookedRooms = 0;

        while (true) {
            System.out.println("\n===== Hotel Reservation System =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Booking Details");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Available Rooms: " + availableRooms);
                    break;

                case 2:
                    if (availableRooms > 0) {
                        availableRooms--;
                        bookedRooms++;
                        System.out.println("Room booked successfully!");
                    } else {
                        System.out.println("No rooms available.");
                    }
                    break;

                case 3:
                    if (bookedRooms > 0) {
                        bookedRooms--;
                        availableRooms++;
                        System.out.println("Reservation cancelled successfully!");
                    } else {
                        System.out.println("No bookings to cancel.");
                    }
                    break;

                case 4:
                    System.out.println("Booked Rooms: " + bookedRooms);
                    System.out.println("Available Rooms: " + availableRooms);
                    break;

                case 5:
                    System.out.println("Thank you for using Hotel Reservation System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}