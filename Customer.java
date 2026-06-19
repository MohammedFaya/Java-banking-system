public class Customer {
    private String name;
    private Account account;
    
    public Customer(String name, Account account) {
    this.name = name;
    this.account = account;
    }
    public String getName(){
        return name;
    }
    public Account getAccount(){
        return account;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setAccount(Account account){
        this.account = account;
    }

}
