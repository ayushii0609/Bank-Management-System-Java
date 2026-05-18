package BankManagementSystem;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Bank bank=new Bank();
        while(true) {
            System.out.println("Enter choice: \n1.Create Account \n2.Display all Accounts \n3.Search Account \n4.Deposit \n5.Withdraw \n6.Delete Account \n7.Transfer money \n8.Exit");
            int choice=-1;
            try{
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Enter valid choice");
            }
            switch (choice) {
                case 1:
                    System.out.println("Enter name:");
                    String name = sc.nextLine();
                    System.out.println("Enter account number");
                    int accountNumber = Integer.parseInt(sc.nextLine());
                    System.out.println("Enter balance");
                    double balance=Double.parseDouble(sc.nextLine());
                    bank.createAccount(name,accountNumber,balance);
                    break;

                case 2:
                    bank.displayAllAccounts();
                    break;

                case 3:
                    System.out.println("Enter account number to be searched");
                    int target = Integer.parseInt(sc.nextLine());
                    if(bank.findAccount(target)!=null)
                        System.out.println("Account found");
                    else System.out.println("Account not found");
                    break;

                case 4:
                    try{
                        System.out.println("Enter account number");
                        int number = Integer.parseInt(sc.nextLine());
                        System.out.println("Enter amount to be deposited");
                        double amt=Double.parseDouble(sc.nextLine());
                        bank.depositMoney(number,amt);
                    }
                    catch(NumberFormatException e){
                        System.out.println("Enter numeric count");
                    }
                    catch(IllegalArgumentException e){
                        System.out.println(e.getMessage());
                    }
                    break;

                case 5:
                    try{
                        System.out.println("Enter account number");
                        int number = Integer.parseInt(sc.nextLine());
                        System.out.println("Enter amount to be deposited");
                        double amt=Double.parseDouble(sc.nextLine());
                        bank.withdrawMoney(number,amt);
                    }

                    catch(NumberFormatException e){
                        System.out.println("Enter numeric amount");
                    }

                    catch (IllegalArgumentException e){
                        System.out.println(e.getMessage());
                    }

                    break;

                case 6:
                    System.out.println("Enter account number to be deleted");
                    int deleteNumber = Integer.parseInt(sc.nextLine());
                    bank.deleteAccount(deleteNumber);
                    break;

                case 7:
                    System.out.println("Enter sender account number and amount");
                    int sender = Integer.parseInt(sc.nextLine());
                    double amt = Double.parseDouble(sc.nextLine());
                    System.out.println("Enter receiver account number");
                    int receiver = Integer.parseInt(sc.nextLine());
                    bank.transferMoney(sender,receiver,amt);
                    break;

                case 8:
                    System.out.println("Thanks for using Bank Management System!!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Choice");
                    break;
            }
        }
    }
}
