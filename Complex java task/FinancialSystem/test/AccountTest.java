

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    private Account account;

    @BeforeEach
    void setUp() {
        account = new Account("ACC001", "Maku", 0 );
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
    void testThatNewAccountHasCorrectOpeningBalance() {
        assertEquals(0, account.getBalance() );
    }

    @Test
    void testThatICanDepositMoneyIntoAccount() {
        assertTrue(account.deposit(500));
    }

    @Test
    void testThatAccountBalanceIncreasesAfterDeposit() {
        account.deposit(500);

        assertEquals(1500, account.getBalance());
    }

    @Test
    void testThatAccountRejectsZeroDeposit() {
        assertFalse(account.deposit(0));

        assertEquals(1000, account.getBalance());
    }

    @Test
    void testThatAccountRejectsNegativeDeposit() {
        assertFalse(account.deposit(-200));

        assertEquals(1000, account.getBalance());
    }

    @Test
    void testThatICanWithdrawMoneyFromAccount() {
        assertTrue(account.withdraw(300));
    }

    @Test
    void testThatAccountBalanceDecreasesAfterWithdrawal() {
        account.withdraw(300);

        assertEquals(700, account.getBalance());
    }

    @Test
    void testThatAccountRejectsWithdrawalGreaterThanAvailableBalance() {
        assertFalse(account.withdraw(1200));

        assertEquals(1000, account.getBalance());
    }

    @Test
    void testThatAccountRejectsZeroWithdrawal() {
        assertFalse(account.withdraw(0));

        assertEquals(1000, account.getBalance());
    }

    @Test
    void testThatAccountRejectsNegativeWithdrawal() {
        assertFalse(account.withdraw(-100));

        assertEquals(1000, account.getBalance());
    }

    @Test
    void testThatAccountCanBeWithdrawnToZeroBalance() {
        assertTrue(account.withdraw(1000));

        assertEquals(0, account.getBalance());
    }

    @Test
    void testThatAccountCannotBeCreatedWithNegativeOpeningBalance() {
        try {
            new Account("ACC001", "John", -100);
            fail("Expected an IllegalArgumentException to be thrown");
        } catch (IllegalArgumentException exception) {
            assertTrue(true);
        }
    }

    @Test
    void testThatAccountCannotBeCreatedWithEmptyAccountNumber() {
        try {
            new Account("", "John", 100);
            fail("Expected an IllegalArgumentException to be thrown");
        } catch (IllegalArgumentException exception) {
            assertTrue(true);
        }
    }


    @Test
    void testThatAccountCannotBeCreatedWithEmptyAccountHolderName() {
        try {
            new Account("ACC002", "", 100);
            fail("Expected an IllegalArgumentException to be thrown");
        } catch (IllegalArgumentException exception) {
            assertTrue(true);
        }
    }

}
