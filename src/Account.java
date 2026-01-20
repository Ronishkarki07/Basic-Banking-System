public class Account extends Customer{
    private int balance;
    private final int accountNumber;
    Account(String FName, String LName, int accountNumber, int balance){
        setFirstName(FName);
        setLastName(LName);
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    public int getAccountNum() {
        return accountNumber;
    }
    public int getBalance() {
        return balance;
    }
    public void deposit (int amount){
        balance += amount;
    }
    public void withdraw(int amount){
        if (balance >= amount){
            balance -= amount;
        } else {
            throw new IllegalArgumentException("Insufficient funds");
        }

    }

}
