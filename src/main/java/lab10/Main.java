package lab10;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        String filePath = "src/main/resources/input.txt";
        double sum = 0;
        int count = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                try {
                    String[] parts = line.split(";");
                    if (parts.length != 2) {
                        throw new IllegalArgumentException("Неверный формат строки (ожидается Число;Локаль)");
                    }
                    
                    String numStr = parts[0].trim();
                    String locStr = parts[1].trim();
                    
                    Locale locale = Locale.forLanguageTag(locStr.replace("_", "-"));
                    NumberFormat nf = NumberFormat.getInstance(locale);
                    Number number = nf.parse(numStr);
                    double val = number.doubleValue();

                    if (Double.isInfinite(val) || Double.isNaN(val)) {
                        throw new InvalidNumberException("Число выходит за пределы допустимых значений: " + numStr);
                    }

                    sum += val;
                    count++;
                    System.out.println("Успешно прочитано: " + val + " (Локаль: " + locStr + ")");

                } catch (ParseException e) {
                    System.err.println("Ошибка парсинга [" + line + "]: строка не является числом для указанной локали.");
                } catch (IllegalArgumentException | InvalidNumberException e) {
                    System.err.println("Ошибка [" + line + "]: " + e.getMessage());
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Ошибка: Файл по адресу " + filePath + " не найден.");
        } catch (IOException e) {
            System.err.println("Ошибка чтения файла: " + e.getMessage());
        } catch (OutOfMemoryError e) {
            System.err.println("Критическая ошибка: Нехватка памяти при чтении файла!");
        }

        System.out.println("\n--- Результаты ---");
        if (count > 0) {
            System.out.println("Количество корректных чисел: " + count);
            System.out.println("Сумма: " + sum);
            System.out.println("Среднее значение: " + (sum / count));
        } else {
            System.out.println("Не найдено ни одного корректного числа.");
        }
    }
}