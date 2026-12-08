package lab6;

public class Main {
    public static void main(String[] args) {
        RevocableDeposit oldDeposit = new RevocableDeposit(10000, "Краткосрочный", "RUB", 0.15);
        
        System.out.println("Старый вклад:");
        System.out.println("Валюта: " + oldDeposit.getCurrency());
        System.out.println("Сумма: " + oldDeposit.getAmount());
        System.out.println("Срок: " + oldDeposit.getDurationType());
        System.out.println("Отзывной: " + (oldDeposit.isRevocable() ? "Да" : "Нет"));
        System.out.println("Начисленные проценты: " + oldDeposit.calculateInterest());
        oldDeposit.earlyWithdraw();

        System.out.println("\nЗакрываем старый вклад и открываем новый в другой валюте...");
        
        IrrevocableDeposit newDeposit = new IrrevocableDeposit(
                oldDeposit.getAmount(),
                oldDeposit.getDurationType(),
                "USD",
                oldDeposit.calculateInterest() / oldDeposit.getAmount()
        );

        System.out.println("\nНовый вклад:");
        System.out.println("Валюта: " + newDeposit.getCurrency());
        System.out.println("Сумма: " + newDeposit.getAmount());
        System.out.println("Срок: " + newDeposit.getDurationType());
        System.out.println("Отзывной: " + (newDeposit.isRevocable() ? "Да" : "Нет"));
        System.out.println("Начисленные проценты: " + newDeposit.calculateInterest());
        newDeposit.checkPenalty();
    }
}