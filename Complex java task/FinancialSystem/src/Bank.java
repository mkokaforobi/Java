

import java.util.ArrayList;


public class Bank {
    private final ArrayList<Account> accounts;

    public Bank() {
        accounts = new ArrayList<>();
    }


    public boolean createAccount(String accountNumber, String accountHolderName, int openingBalance) {
        if (accountExists(accountNumber)) {
            return false;
        }

        Account account = new Account(accountNumber, accountHolderName, openingBalance);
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
            throw new IllegalArgumentException("Account does not exist.");
        }

        return account.getBalance();
    }

    public boolean transfer(String fromAccountNumber, String toAccountNumber, int amount) {
        Account fromAccount = findAccount(fromAccountNumber);
        Account toAccount = findAccount(toAccountNumber);

        if (fromAccount == null || toAccount == null) {
            return false;
        }


        if (fromAccountNumber.equals(toAccountNumber)) {
            return false;
        }

        if (amount <= 0 || amount > fromAccount.getBalance()) {
            return false;
        }



        fromAccount.withdraw(amount);
        toAccount.deposit(amount);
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
