package ATMsystem;
import java.util.Scanner;
class BankAccount{
    private double balance;
    BankAccount(double balance){
        this.balance=balance;
    }
    public void deposit(double amount){
        if(amount>0){
            balance+=amount;
            System.out.println("Deposit successful!");
        }
        else{
            System.out.println("Invalid deposit amount!");
        }
    }
    public boolean withdraw(double amount){
        if(amount<=0){
            System.out.println("Invalid withdrawal amount!");
            return false;
        }
        if(amount>balance){
           System.out.println("Insufficient balance!");
           return false; 
        }
        balance-=amount;
        System.out.println("Withdrawal successful!");
        return true;
        
    }
    public double checkBalance(){
        return balance;
    }
}
class ATM{
    private BankAccount account;
    private Scanner sc;
    ATM(BankAccount account){
        this.account=account;
        sc=new Scanner(System.in);
    }
    public void start(){
        int choice;
        do{
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit"); 
            System.out.println("Enter your choice: "); 
            choice=sc.nextInt();

            switch(choice){
                case 1:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount=sc.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;
                case 2:
                    System.out.print("Enter deposit amount: ");
                    double depositAmmount =sc.nextDouble();
                    account.deposit(depositAmmount);
                    break;
                case 3:
                    System.out.println("Current Balance: " +account.checkBalance());
                    break;
                case 4:
                    System.out.println("Thank you for using our ATM!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }while(choice!=4);
    }
}
public class AtmInterface{
    public static void main(String[] args){
       BankAccount account=new BankAccount(50000);
       ATM atm=new ATM(account);
       atm.start();
    }
}
