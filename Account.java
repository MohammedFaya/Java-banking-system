public abstract class Account {
    private int accountNumber;
    private double balance;

    final double MIN_BALANCE=100;
    public Account(int accountNumber,double balance){
        this.accountNumber=accountNumber;
        this.balance=balance;  

    }

    public void deposit(double amount){
        balance +=amount;
    }

    public void withdraw(double amount) {
    if (balance - amount >= MIN_BALANCE) {
        balance -= amount;
    } else {
        System.out.println("Invalid withdraw!");
     }
    }
    
    public double getBalance() {
    return balance;
    }

    public int getAccountNumber() {
    return accountNumber;
    }

    public final void showRules() {
    System.out.println("Minimum balance is " + MIN_BALANCE);
    }

    public abstract double calculateInterest();
    

}
