import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AccountTest {
    private double epsilon = 1e-6;


    @Test
    public void accountCannotHaveNegativeWithdraw() {
        Account account = new Account(-20);
        Assertions.assertEquals(false, account.withdraw(-20));
    }

    @Test
    public void accountCannotHaveNegativeDeposit() {
        Account account = new Account(-20);
        Assertions.assertEquals(false, account.deposit(-20));
    }
  
    @Test
    public void accountDeposit() {
        Account account = new Account(-20);
        Assertions.assertEquals(true, account.deposit(20));
    }
  
    @Test
    public void accountWithdraw() {
        Account account = new Account(-20);
        account.deposit(40);
        Assertions.assertEquals(true, account.withdraw(20));
    }
  
    @Test
    public void accountOverdraftLimit() {
        Account account = new Account(-20);
        Assertions.assertFalse(account.withdraw(50));
    }
  
    @Test
    public void accountBalanceAfterDeposit() {
        Account account = new Account(-20);
        Assertions.assertTrue(account.deposit(40));
        Assertions.assertEquals(40d, account.getBalance(), epsilon);
    }
  
    @Test
    public void accountBalanceAfterWithdraw() {
        Account account = new Account(-20);
        Assertions.assertTrue(account.deposit(40));
        Assertions.assertTrue(account.withdraw(20));
        Assertions.assertEquals(20d, account.getBalance(), epsilon);
    }
}
