package lab4.factory;

import lab4.entity.Account;
import lab4.entity.CreditAccount;
import lab4.entity.DebitAccount;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AccountFactory {
    private static final Logger logger = LogManager.getLogger(AccountFactory.class);

    public static Account createAccount(String type, String id, double balance, double extraParam) {
        if (type.equalsIgnoreCase("DEBIT")) {
            return new DebitAccount(id, balance, extraParam);
        } else if (type.equalsIgnoreCase("CREDIT")) {
            return new CreditAccount(id, balance, extraParam);
        } else {
            logger.error("Неизвестный тип счета: " + type + ". Счет " + id + " пропущен.");
            return null;
        }
    }
}
