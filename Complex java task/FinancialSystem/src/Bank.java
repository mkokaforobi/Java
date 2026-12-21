
import java.util.ArrayList;

public class Bank {

    private ArrayList<Account> accounts;

    public Bank() {
        accounts = new ArrayList<>();
    }

    public boolean createAccount(Account account) {
        if (account == null || accountExists(account.getAccountNumber())) {
            return false;
        }

        accounts.add(account);
        return true;
    }

    public boolean accountExists(String accountNumber) {
        return findAccount(accountNumber) != null;
    }

    public boolean deposit(String accountNumber, int amount) {
        Account account = findAccount(accountNumber);

        if (account == null) {
            return false;
        }

        return account.deposit(amount);
    }

    public boolean withdraw(String accountNumber, int amount) {
        Account account = findAccount(accountNumber);

        if (account == null) {
            return false;
        }

        return account.withdraw(amount);
    }

    public int getBalance(String accountNumber) {
        Account account = findAccount(accountNumber);

        if (account == null) {
            throw new IllegalArgumentException("Account does not exist");
        }

        return account.getBalance();
    }

    public boolean transfer(String senderAccountNumber,
                            String receiverAccountNumber,
                            int amount) {

        Account sender = findAccount(senderAccountNumber);
        Account receiver = findAccount(receiverAccountNumber);

        if (sender == null || receiver == null) {
            return false;
        }

        if (senderAccountNumber.equals(receiverAccountNumber)) {
            return false;
        }

        if (amount <= 0 || amount > sender.getBalance()) {
            return false;
        }

        sender.withdraw(amount);
        receiver.deposit(amount);

        return true;
    }

    public boolean deleteAccount(String accountNumber) {
        Account account = findAccount(accountNumber);

        if (account == null) {
            return false;
        }

        accounts.remove(account);
        return true;
    }

    public int getAccountCount() {
        return accounts.size();
    }

    private Account findAccount(String accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }

        return null;
    }
}
