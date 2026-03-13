 import java.util.*;

class Reservation {
    String name;
    int trainNo;
    String trainName;
    String classType;
    String date;
    String from;
    String to;
    int pnr;

    public Reservation(int pnr, String name, int trainNo, String trainName,
                       String classType, String date, String from, String to) {
        this.pnr = pnr;
        this.name = name;
        this.trainNo = trainNo;
        this.trainName = trainName;
        this.classType = classType;
        this.date = date;
        this.from = from;
        this.to = to;
    }

    public void display() {
        System.out.println("PNR Number : " + pnr);
        System.out.println("Passenger Name : " + name);
        System.out.println("Train Number : " + trainNo);
        System.out.println("Train Name : " + trainName);
        System.out.println("Class Type : " + classType);
        System.out.println("Date of Journey : " + date);
        System.out.println("From : " + from);
        System.out.println("To : " + to);
    }
}

public class OnlineReservationSystem {

    static Scanner sc = new Scanner(System.in);
    static HashMap<Integer, Reservation> reservations = new HashMap<>();
    static int pnrCounter = 1000;

    public static void main(String[] args) {

        if (!login()) {
            System.out.println("Invalid Login!");
            return;
        }

        while (true) {

            System.out.println("\n===== Online Reservation System =====");
            System.out.println("1. Reservation");
            System.out.println("2. Cancellation");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    reservation();
                    break;
                case 2:
                    cancellation();
                    break;
                case 3:
                    System.out.println("Thank You!");
                    return;
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    static boolean login() {

        System.out.println("===== Login =====");
        System.out.print("Enter Login ID: ");
        String id = sc.next();

        System.out.print("Enter Password: ");
        String pass = sc.next();

        return id.equals("admin") && pass.equals("1234");
    }

    static void reservation() {

        sc.nextLine();

        System.out.println("\n===== Reservation Form =====");

        System.out.print("Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Train Number: ");
        int trainNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Train Name: ");
        String trainName = sc.nextLine();

        System.out.print("Class Type: ");
        String classType = sc.nextLine();

        System.out.print("Date of Journey: ");
        String date = sc.nextLine();

        System.out.print("From: ");
        String from = sc.nextLine();

        System.out.print("To: ");
        String to = sc.nextLine();

        int pnr = pnrCounter++;

        Reservation r = new Reservation(pnr, name, trainNo, trainName,
                classType, date, from, to);

        reservations.put(pnr, r);

        System.out.println("Reservation Successful!");
        System.out.println("Your PNR Number: " + pnr);
    }

    static void cancellation() {

        System.out.println("\n===== Cancellation Form =====");

        System.out.print("Enter PNR Number: ");
        int pnr = sc.nextInt();

        if (reservations.containsKey(pnr)) {

            Reservation r = reservations.get(pnr);

            System.out.println("\nTicket Details:");
            r.display();

            System.out.print("Confirm Cancellation? (yes/no): ");
            String confirm = sc.next();

            if (confirm.equalsIgnoreCase("yes")) {
                reservations.remove(pnr);
                System.out.println("Ticket Cancelled Successfully.");
            } else {
                System.out.println("Cancellation Aborted.");
            }

        } else {
            System.out.println("PNR Number Not Found.");
        }
    }
}