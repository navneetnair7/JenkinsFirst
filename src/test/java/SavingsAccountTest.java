import org.example.SavingsAccount;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SavingsAccountTest {
    @Test
    public void testWithdraw() {
        System.out.println("Testing withdraw");
        double openingBalance = 100;
        double withdrawAmount = 50;
        SavingsAccount savAcc = new SavingsAccount(openingBalance);
        Assertions.assertTrue(savAcc != null);
        System.out.println("Object Creation test case passed");
        savAcc.withdraw(withdrawAmount);
        double expectedBalance = openingBalance - withdrawAmount;
        Assertions.assertEquals(expectedBalance, savAcc.getBalance());
        System.out.println("Withdraw testcase passed");
        System.out.println(savAcc.getBalance());
        System.out.println("Tested withdraw");
    }
}
