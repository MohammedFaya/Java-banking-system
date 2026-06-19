public class Bank {
    private static String bankName = "ABC Bank";
    private Customer[] customers = new Customer[100];
    private int numberOfCustomers = 0;

    public static void displayBankInfo() {
        System.out.println("Bank Name: " + bankName);
    }

    public void addCustomer(String name, Account account) {
        if (numberOfCustomers < customers.length) {
            customers[numberOfCustomers] = new Customer(name, account);
            numberOfCustomers++;
        } else {
            System.out.println("Bank capacity reached!");
        }
    }

    public void displayCustomers() {
        for (int i = 0; i < numberOfCustomers; i++) {
            Customer c = customers[i];
            System.out.println("Customer: " + c.getName());
            System.out.println("Balance: " + c.getAccount().getBalance());
            System.out.println("Interest: " + c.getAccount().calculateInterest());
            System.out.println("----------------------");
        }
    }


    public static void main(String[] args) {

    
    Bank bank = new Bank();

Account acc1 = new SavingsAccount(1, 1000, 0.05);
Account acc2 = new CurrentAccount(2, 2000);
Account acc3 = new SavingsAccount(3, 3000, 0.04);
Account acc4 = new CurrentAccount(4, 1500);
Account acc5 = new SavingsAccount(5, 5000, 0.03);
Account acc6 = new CurrentAccount(6, 2500);


bank.addCustomer("Ali", acc1);
bank.addCustomer("Sara", acc2);
bank.addCustomer("Ahmed", acc3);
bank.addCustomer("Mona", acc4);
bank.addCustomer("Khalid", acc5);
bank.addCustomer("Laila", acc6);


acc1.deposit(500);
acc2.withdraw(300);
acc3.deposit(1000);
acc4.withdraw(200);
acc5.deposit(700);
acc6.withdraw(400);


Bank.displayBankInfo();


acc1.showRules();


bank.displayCustomers();
    }
}