package lab4;

import lab4.entity.Account;
import lab4.entity.DebitAccount;
import lab4.service.BankService;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class BankServiceTest {
    @Test
    public void testSumMethods() {
        List<Account> accounts = new ArrayList<>();
        accounts.add(new DebitAccount("1", 1000, 5));
        accounts.add(new DebitAccount("2", -500, 5));
        accounts.add(new DebitAccount("3", 500, 5));

        assertEquals(1000.0, BankService.getTotalSum(accounts), 0.01);
        assertEquals(1500.0, BankService.getPositiveSum(accounts), 0.01);
        assertEquals(-500.0, BankService.getNegativeSum(accounts), 0.01);
    }

    @Test
    public void testSortAndSearch() {
        List<Account> accounts = new ArrayList<>();
        accounts.add(new DebitAccount("1", 500, 5));
        accounts.add(new DebitAccount("2", -500, 5));
        accounts.add(new DebitAccount("3", 1500, 5));

        BankService.sortByBalance(accounts);
        assertEquals(-500.0, accounts.get(0).getBalance());
        assertEquals(1500.0, accounts.get(2).getBalance());

        List<Account> found = BankService.findByBalanceRange(accounts, 0, 1000);
        assertEquals(1, found.size());
        assertEquals("1", found.get(0).getId());
    }
}
