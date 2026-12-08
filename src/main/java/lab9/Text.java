package lab9;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Text {
    private List<Paragraph> paragraphs = new ArrayList<>();

    public void readFromFile(String filePath) throws IOException {
        String content = new String(Files.readAllBytes(Paths.get(filePath)), "UTF-8");
        content = content.replaceAll("\\s+", " ");

        String[] sentencesArr = content.split("(?<=[.!?])\\s+");
        Paragraph p = new Paragraph();
        for (String s : sentencesArr) {
            if (!s.trim().isEmpty()) {
                p.addSentence(new Sentence(s.trim()));
            }
        }
        paragraphs.add(p);
    }

    public void processTask(String startStr, String endStr) {
        for (Paragraph p : paragraphs) {
            for (Sentence s : p.getSentences()) {
                s.removeLongestSubstring(startStr, endStr);
            }
        }
    }

    public void writeToFile(String filePath) throws IOException {
        StringBuilder sb = new StringBuilder();
        for (Paragraph p : paragraphs) {
            for (Sentence s : p.getSentences()) {
                sb.append(s.getText()).append(" ");
            }
        }
        Files.write(Paths.get(filePath), sb.toString().trim().getBytes("UTF-8"));
    }

    public List<Paragraph> getParagraphs() {
        return paragraphs;
    }
}