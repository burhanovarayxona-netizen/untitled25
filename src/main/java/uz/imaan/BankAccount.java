package uz.imaan;

public class BankAccount {
    private String ownerName;
    private int accountNumber;
    private double balance;


    public BankAccount ( String ownerName, int accountNumber, double balance){
        this.ownerName=ownerName;
        this.accountNumber=accountNumber;
        this.balance=balance;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount){
        balance += amount;
    }
    public void withdraw(double amount){
        if (amount<=balance){
            balance -= amount;
        }else{
            System.out.println("Hisobda pul yetarli emas");
        }
    }
    public void showInfo(){
        System.out.println(" Malumotlar");
        System.out.println("Ismi : " + ownerName);
        System.out.println(" Accaunt nomeri : " + accountNumber);
        System.out.println(" balans : " + balance );
    }































}
