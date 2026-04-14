import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Auth auth = new Auth();
        FinTrackService service = new FinTrackService();

        //  LOGIN
        int attempts = 3;
        while (attempts > 0) {
            System.out.print("Username: ");
            String u = sc.nextLine();

            System.out.print("Password: ");
            String p = sc.nextLine();

            if (auth.login(u, p)) {
                System.out.println("Login successful ");
                break;
            } else {
                attempts--;
                System.out.println("Wrong credentials. Attempts left: " + attempts);
            }
        }
        if (attempts == 0) {
            System.out.println("Too many attempts ");
            sc.close();
            return;
        }
       
        //  MENU
        while (true) {
            
            System.out.println("\n===== FinTrack Menu =====");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View Transactions");
            System.out.println("4. Total Expense");
            System.out.println("5. Show Balance");
            System.out.println("6. Exit");
            
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

        switch (choice) {
                
            case 1:
                System.out.print("Enter income source: ");
                String incTitle = sc.nextLine();
                    
                System.out.print("Enter amount: ");
                double incAmt = sc.nextDouble();
                    
                if (incAmt <= 0) {
                    System.out.println("Invalid amount ");
                    break;
                    }
                    
                service.addIncome(incTitle, incAmt);
                break;
                    
            case 2:
                System.out.print("Enter expense title: ");
                String expTitle = sc.nextLine();
                        
                System.out.print("Enter amount: ");
                double expAmt = sc.nextDouble();
                        
                if (expAmt <= 0) {
                    System.out.println("Invalid amount ");
                    break;
                }
                        
                service.addExpense(expTitle, expAmt);
                break;
                        
            case 3:
                service.viewTransactions();
                break;
                            
            case 4:
                service.totalExpense();
                break;
                                
            case 5:
                service.showBalance();
                break;
                                    
            case 6:
                System.out.println("Exiting... ");
                sc.close();               
                return;
                                        
            default:
                System.out.println("Invalid choice ");
            }  
        }
    }
}