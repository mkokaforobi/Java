
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankTest {

    private Bank bank;
    private Account account;
    private Account secondAccount;

    @BeforeEach
    void setUp() {
        bank = new Bank();

        account = new Account("ACC001", "Maku", 0);
        secondAccount = new Account("ACC002", "John", 0);

        bank.createAccount(account);
        bank.createAccount(secondAccount);
    }

    @Test
    void testThatBankCanBeCreated() {
        assertNotNull(bank);
    }

    @Test
    void testThatBankCanCreateAnAccount() {
        Bank newBank = new Bank();
        Account newAccount = new Account("ACC003", "Ada", 0);

        assertTrue(newBank.createAccount(newAccount));
    }

    @Test
    void testThatBankRejectsDuplicateAccountNumbers() {
        Account duplicateAccount = new Account("ACC001", "Peter", 0);

        assertFalse(bank.createAccount(duplicateAccount));
    }

    @Test
    void testThatBankCanCheckIfAccountExists() {
        assertTrue(bank.accountExists("ACC001"));
    }

    @Test
    void testThatBankReportsFalseForUnknownAccount() {
        assertFalse(bank.accountExists("ACC999"));
    }

    @Test
    void testThatBankCanDepositMoneyIntoAnAccount() {
        assertTrue(bank.deposit("ACC001", 500));
    }

    @Test
    void testThatBankUpdatesBalanceAfterDeposit() {
        bank.deposit("ACC001", 500);

        assertEquals(500, bank.getBalance("ACC001"));
    }

    @Test
    void testThatBankRejectsZeroDeposit() {
        assertFalse(bank.deposit("ACC001", 0));

        assertEquals(0, bank.getBalance("ACC001"));
    }

    @Test
    void testThatBankRejectsNegativeDeposit() {
        assertFalse(bank.deposit("ACC001", -200));

        assertEquals(0, bank.getBalance("ACC001"));
    }

    @Test
    void testThatBankRejectsDepositIntoUnknownAccount() {
        assertFalse(bank.deposit("ACC999", 500));
    }

    @Test
    void testThatBankCanWithdrawMoneyFromAnAccount() {
        bank.deposit("ACC001", 500);

        assertTrue(bank.withdraw("ACC001", 300));
    }

    @Test
    void testThatBankUpdatesBalanceAfterWithdrawal() {
        bank.deposit("ACC001", 1000);
        bank.withdraw("ACC001", 300);

        assertEquals(700, bank.getBalance("ACC001"));
    }

    @Test
    void testThatBankRejectsWithdrawalGreaterThanAvailableBalance() {
        bank.deposit("ACC001", 500);

        assertFalse(bank.withdraw("ACC001", 700));

        assertEquals(500, bank.getBalance("ACC001"));
    }

    @Test
    void testThatBankRejectsZeroWithdrawal() {
        bank.deposit("ACC001", 500);

        assertFalse(bank.withdraw("ACC001", 0));

        assertEquals(500, bank.getBalance("ACC001"));
    }

    @Test
    void testThatBankRejectsNegativeWithdrawal() {
        bank.deposit("ACC001", 500);

        assertFalse(bank.withdraw("ACC001", -100));

        assertEquals(500, bank.getBalance("ACC001"));
    }

    @Test
    void testThatBankRejectsWithdrawalFromUnknownAccount() {
        assertFalse(bank.withdraw("ACC999", 100));
    }

    @Test
    void testThatBankCanReturnAccountBalance() {
        bank.deposit("ACC001", 500);

        assertEquals(500, bank.getBalance("ACC001"));
    }

    @Test
    void testThatBankReportsAnErrorWhenBalanceIsRequestedForAnUnknownAccount() {
        assertThrows(IllegalArgumentException.class, () -> {
            bank.getBalance("ACC999");
        });
    }

    @Test
    void testThatBankCanTransferMoneyBetweenAccounts() {
        bank.deposit("ACC001", 1000);

        assertTrue(bank.transfer("ACC001", "ACC002", 300));
    }

    @Test
    void testThatBankReducesSenderBalanceAfterTransfer() {
        bank.deposit("ACC001", 1000);
        bank.transfer("ACC001", "ACC002", 300);

        assertEquals(700, bank.getBalance("ACC001"));
    }

    @Test
    void testThatBankIncreasesReceiverBalanceAfterTransfer() {
        bank.deposit("ACC001", 1000);
        bank.transfer("ACC001", "ACC002", 300);

        assertEquals(300, bank.getBalance("ACC002"));
    }

    @Test
    void testThatBankRejectsTransferGreaterThanAvailableBalance() {
        bank.deposit("ACC001", 500);

        assertFalse(bank.transfer("ACC001", "ACC002", 700));

        assertEquals(500, bank.getBalance("ACC001"));
        assertEquals(0, bank.getBalance("ACC002"));
    }

    @Test
    void testThatBankRejectsTransferToUnknownAccount() {
        bank.deposit("ACC001", 500);

        assertFalse(bank.transfer("ACC001", "ACC999", 200));
    }

    @Test
    void testThatBankRejectsTransferFromUnknownAccount() {
        assertFalse(bank.transfer("ACC999", "ACC002", 200));
    }

    @Test
    void testThatBankCanDeleteAnAccount() {
        assertTrue(bank.deleteAccount("ACC001"));

        assertFalse(bank.accountExists("ACC001"));
    }
}
