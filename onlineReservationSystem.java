import java.util.*;

class Reservation {
    int pnr;
    String name;
    int trainNo;
    String trainName;
    String classType;
    String date;
    String from;
    String to;

    Reservation(int pnr, String name, int trainNo, String trainName,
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
}

public class onlineReservationSystem{

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Reservation> reservations = new ArrayList<>();
    static Random random = new Random();

    public static void main(String[] args) {

        System.out.println("===== ONLINE RESERVATION SYSTEM =====");

        if (login()) {
            menu();
        } else {
            System.out.println("Invalid Login Credentials!");
        }
    }

    // Login Method
    static boolean login() {
        String Username = "pinky";
        String Password = "123456";

        System.out.print("Enter Username: ");
        String user = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        return user.equals(Username) && pass.equals(Password);
    }

    // Menu Method
    static void menu() {
        while (true) {
            System.out.println("\n1. Reservation");
            System.out.println("2. Cancellation");
            System.out.println("3. View All Reservations");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    reservation();
                    break;
                case 2:
                    cancellation();
                    break;
                case 3:
                    viewReservations();
                    break;
                case 4:
                    System.out.println("Thank You!");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    // Reservation Method
    static void reservation() {

        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Train Number: ");
        int trainNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Train Name: ");
        String trainName = sc.nextLine();

        System.out.print("Enter Class Type: ");
        String classType = sc.nextLine();

        System.out.print("Enter Date of Journey: ");
        String date = sc.nextLine();

        System.out.print("From: ");
        String from = sc.nextLine();

        System.out.print("To: ");
        String to = sc.nextLine();

        int pnr = 100000 + random.nextInt(900000);

        Reservation newReservation = new Reservation(pnr, name, trainNo, trainName,
                classType, date, from, to);

        reservations.add(newReservation);

        System.out.println("\nReservation Successful!");
        System.out.println("Your PNR Number is: " + pnr);
    }

    // Cancellation Method
    static void cancellation() {

        if (reservations.isEmpty()) {
            System.out.println("No Reservations Found!");
            return;
        }

        System.out.print("Enter PNR Number to Cancel: ");
        int pnr = sc.nextInt();

        boolean found = false;

        for (Reservation r : reservations) {
            if (r.pnr == pnr) {
                reservations.remove(r);
                System.out.println("Reservation Cancelled Successfully!");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("PNR Not Found!");
        }
    }

    // View Reservations
    static void viewReservations() {

        if (reservations.isEmpty()) {
            System.out.println("No Reservations Available.");
            return;
        }

        System.out.println("\n===== ALL RESERVATIONS =====");

        for (int i = 0; i < reservations.size(); i++) {
            Reservation r = reservations.get(i);

            System.out.println("----------------------------------");
            System.out.println("PNR: " + r.pnr);
            System.out.println("Name: " + r.name);
            System.out.println("Train No: " + r.trainNo);
            System.out.println("Train Name: " + r.trainName);
            System.out.println("Class: " + r.classType);
            System.out.println("Date: " + r.date);
            System.out.println("From: " + r.from);
            System.out.println("To: " + r.to);
        }
    }

}