package BankManagementSystem;

public class Account {
    private final String name;
    private final int accNumber;
    private double balance;
    int transactions=0;       //to keep track of number of transactions

    Account(String name, int accNumber, double balance){
        this.name = name;
        this.accNumber = accNumber;
        this.balance = balance;
    }

    public  void deposit(double amt){                    //method to deposit money in account
        if(amt<=0){ //negative amount can't be deposited it decreases balance
            throw new IllegalArgumentException("Amount must be positive");
        }
        System.out.println("Initial Balance: "+balance);
        balance += amt;
        transactions++;
        System.out.println("Updated Balance: "+balance);
    }

    public void withdraw(double amt) throws InsufficientBalanceException{                     //method to withdraw money from account

        if(amt<=0){ //negative amount can't be withdrawn it increases balance
            throw new IllegalArgumentException("Amount must be greater than 0"); //built-in exception for invalid input
        }
        if(balance < amt) {

            throw new InsufficientBalanceException("Insufficient Balance");           //Custom exception
        }

        System.out.println("Initial Balance: "+balance);
        balance -= amt;
        transactions++;
        System.out.println("Balance after withdrawal: "+balance);

    }

    //getter methods to fetch account details
    public String getName() {
        return name;
    }

    public double getBalance(){
        return balance;
    }

    public int getAccNumber() {
        return accNumber;
    }

    public void display(){       //method to display account details
        System.out.println("---USER DETAILS---");
        System.out.println("Account holder name: "+getName());
        System.out.println("Account Number: "+getAccNumber());
        System.out.println("Balance: "+getBalance());
        System.out.println("Total Transactions: "+transactions);
    }

}
