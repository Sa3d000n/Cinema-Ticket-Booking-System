
import java.util.Scanner;

public class Main {

    public static void initializeSeats(char[][] seats) {
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                seats[i][j] = 'O';
            }
        }
    }

    public static void displaySeats(char[][] seats) {
        System.out.println("Displaying all seats...");
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void displayMovies(String[] movieNames) {
        System.out.println("Displaying all available movies...");
        for (int i = 0; i < movieNames.length; i++) {
            System.out.println(movieNames[i]);
        }
    }

    public static void bookSeat(char[][] seats, Scanner scan) {
        System.out.println("Please enter the row and column number to book a seat:");
        String seat = scan.next();
        if (seat.length() != 2) {
            System.out.println("Invalid Seat.");
            return;
        }
        int row = Integer.parseInt(seat.substring(0, 1));
        int column = Integer.parseInt(seat.substring(1, 2));
        if (row >= 1 && row <= 5 && column >= 1 && column <= 6) {
            if (seats[row - 1][column - 1] == 'O') {
                System.out.println("Seat booked successfully");
                seats[row - 1][column - 1] = 'X';
            } else {
                System.out.println("Seat is booked by another person");
            }
        } else {
            System.out.println("Invalid Seat.");
        }
    }

    public static void cancelSeat(char[][] seats, Scanner scan) {
        System.out.println("Please enter the row and column number of the seat you want to cancel:");
        String seat = scan.next();
        if (seat.length() != 2) {
            System.out.println("Invalid Seat.");
            return;
        }
        int row = Integer.parseInt(seat.substring(0, 1));
        int column = Integer.parseInt(seat.substring(1, 2));
        if (row >= 1 && row <= 5 && column >= 1 && column <= 6) {
            if (seats[row - 1][column - 1] == 'X') {
                System.out.println("Seat canceled successfully");
                seats[row - 1][column - 1] = 'O';
            } else {
                System.out.println("Seat is not booked at all!");
            }
        } else {
            System.out.println("Invalid Seat.");
        }
    }

    public static void displayBookedAndEmpty(char[][] seats) {
        int available = 0;
        int booked = 0;
        System.out.println("Displaying the number of available and booked seats...");

        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {

                if (seats[i][j] == 'O') {
                    available++;
                } else if (seats[i][j] == 'X') {
                    booked++;
                }
            }
        }

        System.out.println("Available Seats: " + available);
        System.out.println("Booked Seats: " + booked);
    }

    public static void main(String[] args) {
        char[][] seats = new char[5][6];
        String[] movieNames = {"Superman", "Avatar", "Minecraft", "Inside out", "F1"};
        boolean showMenu = true;
        Scanner scan = new Scanner(System.in);
        initializeSeats(seats);
        do {

            System.out.println("Choose one of these choices");
            System.out.println("1. Display Seats\n"
                    + "2. Book Seat\n"
                    + "3. Cancel Booking\n"
                    + "4. Show All Movies\n"
                    + "5. Show Number of Available and Booked Seats\n"
                    + "0. Exit");
            int choice = scan.nextInt();
            switch (choice) {
                case 1:
                    displaySeats(seats);
                    break;

                case 2: {
                    bookSeat(seats, scan);
                    break;
                }

                case 3: {
                    cancelSeat(seats, scan);
                    break;
                }

                case 4:
                    displayMovies(movieNames);
                    break;

                case 5: {
                    displayBookedAndEmpty(seats);
                    break;
                }
                case 0:
                    System.out.println("Exiting the Movie Booking System. Goodbye!");
                    showMenu = false;
                    break;

                default:
                    System.out.println("Invalid choice! Please select a valid option (0-5).");
                    break;
            }
        } while (showMenu);

    }
}
