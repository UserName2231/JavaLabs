package lab9;

public class Main {
    public static void main(String[] args) {
        Text text = new Text();
        String inputPath = "src/main/resources/input.txt";
        String outputPath = "src/main/resources/output.txt";

        try {
            text.readFromFile(inputPath);
            
            // Выводим исходный текст (уже без лишних пробелов)
            System.out.println("Исходный текст:");
            for (Paragraph p : text.getParagraphs()) {
                for (Sentence s : p.getSentences()) {
                    System.out.println("  " + s.getText());
                }
            }

            // Выполняем задание (удаляем самую длинную подстроку в скобках)
            text.processTask("[", "]");

            System.out.println("\nОбработанный текст:");
            for (Paragraph p : text.getParagraphs()) {
                for (Sentence s : p.getSentences()) {
                    System.out.println("  " + s.getText());
                }
            }

            text.writeToFile(outputPath);
            System.out.println("\nРезультат сохранен в " + outputPath);

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}