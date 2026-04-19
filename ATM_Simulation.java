import java.util.*;
public class ATM_Simulation {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int Data_pin[] = {1234,5678,1122,1133,2222,5555};
        double Amount[] = {100.0,200.0,300.0,400.0,234346.5,356.5};

        System.out.println("Enter Atm Pin : ");
        int pin = sc.nextInt();

        int user = -1;
        for(int i=0;i<Data_pin.length;i++){
            if(Data_pin[i]==pin){
                user = i;
                break;
            }
        }

        if(user == -1){
            System.out.println("Invalid Pin "); 
            return; 
        }

        int choice;
        while(true){
            System.out.println("\n\n---ATM MENU---");
            System.out.println("1. Check Balance: ");
            System.out.println("2. Deposit: ");
            System.out.println("3. Withdraw: ");
            System.out.println("4. Exit");
            System.out.println("Enter your Choice: ");
            choice =sc.nextInt();
            switch(choice){
                case 1: System.out.println("Balance : "+ Amount[user]);
                    break;
                case 2: System.out.println("Enter amount : ");
                        double D_amt = sc.nextInt();
                        Amount[user]=Amount[user]+D_amt;
                        System.out.println("Amount Deposit Successfully.");
                    break;
                case 3: System.out.println("Enter Amount : ");
                        double W_amt = sc.nextInt();
                        Amount[user]=Amount[user]-W_amt;
                        System.out.println("Amount Withdraw Successfully.");
                    break;
                case 4: System.out.println("Thank You.");
                    return;
                default : System.out.println("You have Entered invalid choice.");

            }
        }

    }
}
