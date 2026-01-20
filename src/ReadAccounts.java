import java.io.*;
import java.util.*;

public class ReadAccounts {
    private BufferedReader reader;
    private final String url;

    ReadAccounts(String URl){
        this.url = URl;
    }

    public LinkedList<String> getFirstNames(){
        LinkedList<String> firstNames = new LinkedList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(url))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    firstNames.add(parts[0].trim());
                }
            }
            System.out.println("First Names: "+ firstNames);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return firstNames;
    }
    public LinkedList<String> getLastNames(){
        LinkedList<String> lastNames = new LinkedList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(url))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    lastNames.add(parts[1].trim());
                }
            }
            System.out.println("Last Names: " + lastNames);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return lastNames;
    }
    public LinkedList<Integer> getAccounts(){
        LinkedList<Integer> accountList = new LinkedList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(url))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    accountList.add(Integer.parseInt(parts[2].trim()));
                }
            }
            System.out.println("Account Number List: " + accountList);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return accountList;
    }
    public LinkedList<Integer> getBalances(){
        LinkedList<Integer> balanceList = new LinkedList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(url))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    balanceList.add(Integer.parseInt(parts[3].trim()));
                }
            }
            System.out.println("Balances of account numbers " + " is " + balanceList);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return balanceList;
    }
public void updateAllAccountsCSV(LinkedList<Account> accounts) {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(url))) {
        for (Account acc : accounts) {
            writer.write(String.format("%s,%s,%d,%d%n",
                    acc.getFirstName(),
                    acc.getLastName(),
                    acc.getAccountNum(),
                    acc.getBalance()));
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
}
}
