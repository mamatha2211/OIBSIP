import java.util.Scanner;
class onlineExamination{
     static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args){
        
        System.out.println("=====Online Examination System=====");
        login();
    }
    // login Method
    static boolean login(){
        String correctUserName = "pinky";
        String correctPassword = "987123";
        
        System.out.println("Enter Username:");
        String userName  = sc.nextLine();
        System.out.println("Enter Password:");
        String password = sc.nextLine();
        if(userName.equals(correctUserName) && password.equals(correctPassword)){
            System.out.println("Login Successful");
            menu();
            return true;
        }else{
            System.out.println("Login Failed");
            return false;
        }

    }
    // Menu Method
    static void menu(){
        while(true){
            System.out.println("\n1.Update Profile");
            System.out.println("2.Start Exam");
            System.out.println("3.LogOut");
            System.out.println("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                    updateProfile();
                    break;
                case 2:
                    startExam();
                    break;
                case 3:
                    System.out.println("LoggedOut Successfully!");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
    // Update Profile
    static void updateProfile(){
        System.out.println("Enter New Password:");
        String newPass = sc.next();
        System.out.println("Password Updated Successfully");

    }
    // Start Exam
    static void startExam(){
        int score = 0;
       System.out.println("Q1.Which method is the starting point of a Java program?");
       System.out.println("1 start()");
       System.out.println("2 run()");
       System.out.println("3 main()");
       System.out.println("4 int()");
        int answer = sc.nextInt();
        if(answer == 3){
            score++;
        }
       System.out.println("Q2.Which symbol is used to end a statement in Java?");
       System.out.println("1 :");
       System.out.println("2 ;");
       System.out.println("3 .");
       System.out.println("4 ,");
       answer = sc.nextInt();
       if(answer == 2){
        score++;
       }
       System.out.println("Q3.Which data type is used to store whole numbers?");
       System.out.println("1 float");
       System.out.println("2 boolean;");
       System.out.println("3 string");
       System.out.println("4 int");
       answer = sc.nextInt();
       if(answer == 4){
        score++;
       }
       System.out.println("Q4.Which operator is used for comparison in Java?");
       System.out.println("1 ==");
       System.out.println("2 !=");
       System.out.println("3 :=");
       System.out.println("4 >=");
       answer = sc.nextInt();
       if(answer == 1){
        score++;
       }
       System.out.println("Q5.Which loop is used when the number of iterations is known?");
       System.out.println("1 dowhile");
       System.out.println("2 for");
       System.out.println("3 while");
       System.out.println("4 if");
       answer = sc.nextInt();
       if(answer == 2){
        score++;
       }
       long startTime = System.currentTimeMillis();
       long endTime = System.currentTimeMillis();
       long timeTaken = (endTime - startTime) / 1000;

        System.out.println("\n===== EXAM RESULT =====");
        System.out.println("Your Score: " + score + "/5");
        System.out.println("Time Taken: " + timeTaken + " seconds");
    }
}