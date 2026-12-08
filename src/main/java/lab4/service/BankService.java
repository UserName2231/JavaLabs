package lab4.service;

import lab4.entity.Account;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class BankService {
    public static void sortByBalance(List<Account> accounts) {
        accounts.sort(Comparator.comparing(Account::getBalance));
    }

    public static double getTotalSum(List<Account> accounts) {
        return accounts.stream().mapToDouble(Account::getBalance).sum();
    }

    public static double getPositiveSum(List<Account> accounts) {
        return accounts.stream().filter(a -> a.getBalance() > 0).mapToDouble(Account::getBalance).sum();
    }

    public static double getNegativeSum(List<Account> accounts) {
        return accounts.stream().filter(a -> a.getBalance() < 0).mapToDouble(Account::getBalance).sum();
    }

    public static List<Account> findByBalanceRange(List<Account> accounts, double min, double max) {
        return accounts.stream()
                .filter(a -> a.getBalance() >= min && a.getBalance() <= max)
                .collect(Collectors.toList());
    }
}
