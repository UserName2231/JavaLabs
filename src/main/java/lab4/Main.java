package lab4;

import lab4.entity.Account;
import lab4.entity.Client;
import lab4.factory.AccountFactory;
import lab4.service.BankService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        Client client = new Client("Иванов Иван");
        String filePath = "src/main/resources/data.txt";

        try {
            List<String> lines = Files.readAllLines(Paths.get(filePath));
            for (String line : lines) {
                String[] parts = line.split(";");
                if (parts.length != 4) {
                    logger.warn("Некорректная строка: " + line);
                    continue;
                }
                try {
                    String type = parts[0];
                    String id = parts[1];
                    double balance = Double.parseDouble(parts[2]);
                    double extra = Double.parseDouble(parts[3]);

                    Account acc = AccountFactory.createAccount(type, id, balance, extra);
                    if (acc != null) {
                        client.addAccount(acc);
                    }
                } catch (NumberFormatException e) {
                    logger.error("Ошибка парсинга числа в строке: " + line);
                }
            }
        } catch (Exception e) {
            logger.error("Ошибка чтения файла: " + e.getMessage());
            return;
        }

        List<Account> accounts = client.getAccounts();
        logger.info("Клиент: " + client.getName());
        logger.info("Всего добавлено счетов: " + accounts.size());

        logger.info("Общая сумма: " + BankService.getTotalSum(accounts));
        logger.info("Сумма положительных: " + BankService.getPositiveSum(accounts));
        logger.info("Сумма отрицательных: " + BankService.getNegativeSum(accounts));

        BankService.sortByBalance(accounts);
        logger.info("Счета после сортировки по балансу:");
        for (Account a : accounts) {
            logger.info("Счет " + a.getId() + " (" + a.getType() + "): " + a.getBalance());
        }

        double minRange = -1000;
        double maxRange = 1600;
        logger.info("Поиск счетов с балансом от " + minRange + " до " + maxRange + ":");
        List<Account> found = BankService.findByBalanceRange(accounts, minRange, maxRange);
        for (Account a : found) {
            logger.info("Найден счет " + a.getId() + " с балансом " + a.getBalance());
        }
    }
}
