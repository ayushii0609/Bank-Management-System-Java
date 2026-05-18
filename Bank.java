package BankManagementSystem;
import java.util.*;
public class Bank {
    private final ArrayList<Account> accounts;
    public Bank(){
        accounts = new ArrayList<>();
    }

    public void createAccount(String name, int accNumber, double balance){
        if(findAccount(accNumber)!=null){
            System.out.println("Account already exists");
        }
        else{
            Account acc = new Account(name,accNumber,balance);
            accounts.add(acc);
            System.out.println("Account created successfully!!");
        }
    }

    public void displayAllAccounts(){
        if(accounts.isEmpty()) System.out.println("No accounts found");
        else {
            for(Account account:accounts) {
                account.display();
            }
        }
    }

    public Account findAccount(int accNumber){
        if(!accounts.isEmpty()){
            for(Account account:accounts){
                if(account.getAccNumber() == accNumber){
                    return account;
                }
            }
        }
        return null;
    }

    public void depositMoney(int accountNumber, double amount){
        Account acc = findAccount(accountNumber);
        if(acc==null){
            System.out.println("Account not found");
        }else{
            acc.deposit(amount);
        }
    }

    public void withdrawMoney(int accountNumber, double amount){
        Account acc = findAccount(accountNumber);
        if(acc==null){
            System.out.println("Account not found");
        }else{
            try {
                acc.withdraw(amount);
            } catch (InsufficientBalanceException | IllegalArgumentException e) {
                System.out.println("Error occurred: " + e.getMessage());
            }
        }
    }

    public void deleteAccount(int accountNumber){
        Account acc = findAccount(accountNumber);
        if(acc==null){
            System.out.println("Account not found");
        }else{
            accounts.remove(acc);
            System.out.println("Account deleted successfully!!");
        }
    }

    public void transferMoney(int senderAcc, int receiverAcc, double amt){
        Account sender = findAccount(senderAcc);
        if(sender==null) {
            System.out.println("Sender account not found!");
            return;
        }
        Account receiver = findAccount(receiverAcc);
        if(receiver==null){
            System.out.println("Receiver account not found");
            return;
        }
        try{
            sender.withdraw(amt);
            receiver.deposit(amt);
            System.out.println("Successfully transferred money");
        } catch (InsufficientBalanceException | IllegalArgumentException e) {
            System.out.println("Error occurred: "+e.getMessage());
        }

    }
}
