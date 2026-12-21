
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    private Account account;

    @BeforeEach
    void setUp() {
        account = new Account("ACC001", "Maku", 0);
    }

    @Test
    void testThatAccountCanBeCreated() {
        assertNotNull(account);
    }

    @Test
    void testThatNewAccountHasCorrectAccountNumber() {
        assertEquals("ACC001", account.getAccountNumber());
    }

    @Test
    void testThatNewAccountHasCorrectAccountHolderName() {
        assertEquals("Maku", account.getAccountHolderName());
    }

    @Test
    void testThatNewAccountHasZeroOpeningBalance() {
        assertEquals(0, account.getBalance());
    }

    @Test
    void testThatICanDepositMoneyIntoAccount() {
        assertTrue(account.deposit(500));
    }

    @Test
    void testThatAccountBalanceIncreasesAfterDeposit() {
        account.deposit(500);
        assertEquals(500, account.getBalance());
    }

    @Test
    void testThatAccountRejectsZeroDeposit() {
        assertFalse(account.deposit(0));
        assertEquals(0, account.getBalance());
    }

    @Test
    void testThatAccountRejectsNegativeDeposit() {
        assertFalse(account.deposit(-200));
        assertEquals(0, account.getBalance());
    }

    @Test
    void testThatICanWithdrawMoneyFromAccount() {
        account.deposit(500);
        assertTrue(account.withdraw(300));
    }

    @Test
    void testThatAccountBalanceDecreasesAfterWithdrawal() {
        account.deposit(1000);
        account.withdraw(300);
        assertEquals(700, account.getBalance());
    }

    @Test
    void testThatAccountRejectsWithdrawalGreaterThanAvailableBalance() {
        account.deposit(500);
        assertFalse(account.withdraw(1200));
        assertEquals(500, account.getBalance());
    }

    @Test
    void testThatAccountRejectsZeroWithdrawal() {
        account.deposit(500);
        assertFalse(account.withdraw(0));
        assertEquals(500, account.getBalance());
    }

    @Test
    void testThatAccountRejectsNegativeWithdrawal() {
        account.deposit(500);
        assertFalse(account.withdraw(-100));
        assertEquals(500, account.getBalance());
    }

    @Test
    void testThatAccountCanBeWithdrawnToZeroBalance() {
        account.deposit(1000);
        assertTrue(account.withdraw(1000));
        assertEquals(0, account.getBalance());
    }

    @Test
    void testThatAccountCannotBeCreatedWithNegativeOpeningBalance() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Account("ACC002", "John", -100);
        });
    }

    @Test
    void testThatAccountCannotBeCreatedWithEmptyAccountNumber() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Account("", "John", 100);
        });
    }

    @Test
    void testThatAccountCannotBeCreatedWithEmptyAccountHolderName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Account("ACC003", "", 100);
        });
    }
}
