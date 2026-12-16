

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;



public class BankTest {

    private Bank bank;

    @BeforeEach
    void setUp() {
        bank = new Bank();
        bank.createAccount("ACC001", "Maku", 1000);
        bank.createAccount("ACC002", "Ada", 500);
    }



    @Test
    void testThatBankCanBeCreated() {
        assertNotNull(bank);
    }

    @Test
    void testThatBankCanCreateAnAccount() {
        assertTrue(bank.createAccount("ACC003", "Chika", 200));

        assertEquals(3, bank.getAccountCount());
    }

    @Test
    void testThatNewAccountIsAddedToBank() {
        bank.createAccount("ACC003", "Chika", 200);

        assertTrue(bank.accountExists("ACC003"));
    }

    @Test
    void testThatBankDoesNotCreateAnAccountWithDuplicateAccountNumber() {
        assertFalse(bank.createAccount("ACC001", "Another Person", 300));

        assertEquals(2, bank.getAccountCount());
        assertEquals(1000, bank.getBalance("ACC001"));
    }





    @Test
    void testThatBankCanConfirmIfAnAccountExists() {
        assertTrue(bank.accountExists("ACC001"));
    }

    @Test
    void testThatBankReturnsFalseForAnAccountThatDoesNotExist() {
        assertFalse(bank.accountExists("ACC999"));
    }

    @Test
    void testThatICanDepositMoneyIntoAnAccountThroughTheBank() {
        assertTrue(bank.deposit("ACC001", 200));

        assertEquals(1200, bank.getBalance("ACC001"));
    }



    @Test
    void testThatBankRejectsDepositIntoAnAccountThatDoesNotExist() {
        assertFalse(bank.deposit("ACC999", 200));
    }


    @Test
    void testThatBankRejectsZeroDeposit() {
        assertFalse(bank.deposit("ACC001", 0));

        assertEquals(1000, bank.getBalance("ACC001"));
    }

    @Test
    void testThatBankRejectsNegativeDeposit() {
        assertFalse(bank.deposit("ACC001", -200));

        assertEquals(1000, bank.getBalance("ACC001"));
    }

    @Test
    void testThatICanWithdrawMoneyFromAnAccountThroughTheBank() {
        assertTrue(bank.withdraw("ACC001", 300));

        assertEquals(700.00, bank.getBalance("ACC001"));
    }



    @Test
    void testThatBankRejectsWithdrawalGreaterThanAvailableBalance() {
        assertFalse(bank.withdraw("ACC001", 1500));

        assertEquals(1000, bank.getBalance("ACC001"));
    }

    @Test
    void testThatBankRejectsWithdrawalFromAnAccountThatDoesNotExist() {
        assertFalse(bank.withdraw("ACC999", 100));
    }

    @Test
    void testThatICanTransferMoneyBetweenTwoAccounts() {
        assertTrue(bank.transfer("ACC001", "ACC002", 200));

        assertEquals(800.00, bank.getBalance("ACC001"));
        assertEquals(700.00, bank.getBalance("ACC002"));
    }

    @Test
    void testThatTransferDoesNotChangeBalancesWhenThereIsNotEnoughMoney() {
        assertFalse(bank.transfer("ACC001", "ACC002", 1500));

        assertEquals(1000, bank.getBalance("ACC001"));
        assertEquals(500.00, bank.getBalance("ACC002"));
    }


    @Test
    void testThatBankRejectsTransferFromAnAccountThatDoesNotExist() {
        assertFalse(bank.transfer("ACC999", "ACC002", 100));
    }


    @Test
    void testThatBankRejectsTransferToAnAccountThatDoesNotExist() {
        assertFalse(bank.transfer("ACC001", "ACC999", 100));
    }

    @Test
    void testThatBankRejectsTransferBetweenTheSameAccount() {
        assertFalse(bank.transfer("ACC001", "ACC001", 100));

        assertEquals(1000, bank.getBalance("ACC001"));
    }

    @Test
    void testThatBankRejectsZeroTransfer() {
        assertFalse(bank.transfer("ACC001", "ACC002", 0));

        assertEquals(1000, bank.getBalance("ACC001"));
        assertEquals(500.00, bank.getBalance("ACC002"));
    }

    @Test
    void testThatBankCanReturnTheBalanceOfAnAccount() {
        assertEquals(1000, bank.getBalance("ACC001"));
    }



    @Test
    void testThatBankReportsAnErrorWhenBalanceIsRequestedForAnUnknownAccount() {
        try {
            bank.getBalance("ACC999");
            fail("Expected an IllegalArgumentException to be thrown");
        } catch (IllegalArgumentException exception) {
            assertTrue(true);
        }
    }



    @Test
    void testThatBankCanDeleteAnAccount() {
        assertTrue(bank.deleteAccount("ACC002"));

        assertFalse(bank.accountExists("ACC002"));
    }




    @Test
    void testThatBankDecreasesAccountCountAfterDeletingAnAccount() {
        bank.deleteAccount("ACC002");

        assertEquals(1, bank.getAccountCount());
    }


    @Test
    void testThatBankCannotDeleteAnAccountThatDoesNotExist() {
        assertFalse(bank.deleteAccount("ACC999"));

        assertEquals(2, bank.getAccountCount());
    }


    @Test
    void testThatDeletingOneAccountDoesNotAffectAnotherAccount() {
        bank.deleteAccount("ACC002");

        assertTrue(bank.accountExists("ACC001"));
        assertEquals(1000, bank.getBalance("ACC001"));
    }
}
