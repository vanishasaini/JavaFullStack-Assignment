import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BankAccountTest {

    private BankAccouunt account;

    @BeforeEach
    void setUp() {
        account = new BankAccouunt(1000); // Initial balance
    }

    // 1. Verify initial balance
    @Test
    void testInitialBalance() {
        assertEquals(1000, account.getBalance());
    }

    // 2. Deposit valid amount
    @Test
    void testDeposit() {
        account.deposit(500);
        assertEquals(1500, account.getBalance());
    }

    // 3. Deposit negative amount
    @Test
    void testDepositNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> {
            account.deposit(-100);
        });
    }

    // 4. Withdraw valid amount
    @Test
    void testWithdraw() {
        account.withdraw(300);
        assertEquals(700, account.getBalance());
    }

    // 5. Withdraw more than balance
    @Test
    void testWithdrawInsufficientBalance() {
        assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(2000);
        });
    }
}