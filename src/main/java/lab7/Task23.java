package lab7;

import java.util.function.Function;

public class Task23 {
    @FunctionalInterface
    public interface CustomNumberToWords {
        String convert(long number);
    }

    public static void main(String[] args) {
        long number = 123456;

        CustomNumberToWords custom = Task23::numToWords;
        Function<Long, String> builtIn = Task23::numToWords;

        System.out.println("Задание 23 (Кастомный): " + custom.convert(number));
        System.out.println("Задание 23 (Встроенный): " + builtIn.apply(number));
    }

    private static String numToWords(long num) {
        if (num == 0) return "ноль";
        String[] units = {"", "один", "два", "три", "четыре", "пять", "шесть", "семь", "восемь", "девять"};
        String[] unitsF = {"", "одна", "две", "три", "четыре", "пять", "шесть", "семь", "восемь", "девять"};
        String[] teens = {"десять", "одиннадцать", "двенадцать", "тринадцать", "четырнадцать", "пятнадцать", "шестнадцать", "семнадцать", "восемнадцать", "девятнадцать"};
        String[] tens = {"", "", "двадцать", "тридцать", "сорок", "пятьдесят", "шестьдесят", "семьдесят", "восемьдесят", "девяносто"};
        String[] hundreds = {"", "сто", "двести", "триста", "четыреста", "пятьсот", "шестьсот", "семьсот", "восемьсот", "девятьсот"};
        
        StringBuilder sb = new StringBuilder();
        
        if (num < 0) {
            sb.append("минус ");
            num = Math.abs(num);
        }

        int millions = (int) (num / 1_000_000);
        int thousands = (int) ((num / 1_000) % 1_000);
        int remainder = (int) (num % 1_000);

        if (millions > 0) {
            sb.append(hundreds[millions / 100]).append(" ");
            int remMill = millions % 100;
            if (remMill >= 10 && remMill < 20) sb.append(teens[remMill - 10]).append(" ");
            else {
                sb.append(tens[remMill / 10]).append(" ");
                sb.append(units[remMill % 10]).append(" ");
            }
            if (millions % 10 == 1 && millions % 100 != 11) sb.append("миллион ");
            else if (millions % 10 >= 2 && millions % 10 <= 4 && (millions % 100 < 10 || millions % 100 >= 20)) sb.append("миллиона ");
            else sb.append("миллионов ");
        }

        if (thousands > 0) {
            sb.append(hundreds[thousands / 100]).append(" ");
            int remTh = thousands % 100;
            if (remTh >= 10 && remTh < 20) sb.append(teens[remTh - 10]).append(" ");
            else {
                sb.append(tens[remTh / 10]).append(" ");
                sb.append(unitsF[remTh % 10]).append(" ");
            }
            if (thousands % 10 == 1 && thousands % 100 != 11) sb.append("тысяча ");
            else if (thousands % 10 >= 2 && thousands % 10 <= 4 && (thousands % 100 < 10 || thousands % 100 >= 20)) sb.append("тысячи ");
            else sb.append("тысяч ");
        }

        if (remainder > 0) {
            sb.append(hundreds[remainder / 100]).append(" ");
            int rem = remainder % 100;
            if (rem >= 10 && rem < 20) sb.append(teens[rem - 10]).append(" ");
            else {
                sb.append(tens[rem / 10]).append(" ");
                sb.append(units[rem % 10]).append(" ");
            }
        }

        return sb.toString().trim().replaceAll("\\s+", " ");
    }
}