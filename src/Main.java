import java.util.LinkedList;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        Account account1 = new Account("Jeffrey", "Ting", 1, 2000);
        Account account2 = new Account("Hiran", "Patel", 2, 1000);

        System.out.println("Account1 Balance: "+ account1.getBalance());
        System.out.println("Account2 Balance: " + account2.getBalance());

        account1.deposit(250);
        System.out.println(account1.getFirstName() + " account total Balance: " + account1.getBalance());

        account2.withdraw(500);
        System.out.println("Account2 total Balance: " + account2.getBalance());

        Transaction t = new Transaction();
        t.transfer(account1, account2, 250);
        System.out.println("Account1 New Balance: " + account1.getBalance());
        System.out.println("Account2 New Balance: " + account2.getBalance());
        System.out.println();

        String file = "Accounts.csv";
        ReadAccounts readAccounts = new ReadAccounts(file);

        LinkedList<String> firstNames = readAccounts.getFirstNames();
        LinkedList<String> lastNames = readAccounts.getLastNames();
        LinkedList<Integer> accountList = readAccounts.getAccounts();
        LinkedList<Integer> balanceList = readAccounts.getBalances();

        LinkedList<Account> accounts = new LinkedList<>();
        for (int i = 0; i < firstNames.size(); i++) {
            accounts.add(new Account(
                    firstNames.get(i),
                    lastNames.get(i),
                    accountList.get(i),
                    balanceList.get(i)
            ));
        }
        System.out.println("\nInitial Accounts from CSV:");
        for (Account acc : accounts) {
            System.out.println(acc.getFirstName() + " " + acc.getLastName() + " | AccNumber: " + acc.getAccountNum()
                    + " | Balance: Rs" + acc.getBalance());
        }

        GUI gui = new GUI(accounts, readAccounts);
        gui.setVisible(true);
        gui.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}