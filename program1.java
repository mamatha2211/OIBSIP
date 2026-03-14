import java.util.*;
class program1{
static Scanner sc = new Scanner(System.in);
static ArrayList<Reservation> reservations = new ArrayList<>();
    public static void main(String[] args){
        if(login())
         menu();
        else
        System.out.println("invalid Login!");

        
    }
    static boolean login(){
        String userName = "sravani";
        String password = "123456";
        System.out.println("Enter UserName:");
        String user = sc.nextLine();
        System.out.println("Enter Password:");
        String pass = sc.nextLine();
        return user.equals(userName) && pass.equals(password);
    }
    static void menu(){
        while(true){
            System.out.println("\n1. Reservation");
            System.out.println("2. Cancellation");
            System.out.println("3. View All Reservations:");
            System.out.println("4.Exit");
            System.out.println("Enter Choice:");
            int choice  = sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                    reservation();
                    break;
                case 2:
                    cancellation();
                    break;
                case 3:
                    viewAllReservations();
                case 4:
                    System.out.println("Thank You!");
                    System.exit(0);
                default:
                    System.out.println("invalid choice!");

            }
        }
    }
    static void reservation(){
        System.out.println("Enter Name:");
        String name = sc.nextLine();
        System.out.println("Enter Train Number:");
        String trainNum = sc.nextLine();
        sc.nextLine();
        System.out.println("Enter Class Type:");
        String classType = sc.nextLine();
        System.out.println("Enter date");
        String date = sc.nextLine();
        System.out.println("From:");
        String from = sc.nextLine();
        System.out.println("To:");
        String to = sc.nextLine();
        int pnr = new Random().nextInt(10000);
        System.out.println("Reservation Successful!");
        System.out.println("Your PNR Number: " + pnr);
    }
    static void cancellation(){
        System.out.println("Enter PNR Number:");
        int pnr = sc.nextInt();
        System.out.println("Ticket Cancelled Successfully for PNR: " + pnr);

    }
    static void viewAllReservations(){
        if(reservations.isEmpty()){
            System.out.println("No Reservations Available.");
            return;
        }
        System.out.println("\n =======All Reservations========");
        for(int i=0;i<reservations.size();i++){
            Reservations r = reservations.get(i);
            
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