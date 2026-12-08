package lab9;

import java.util.ArrayList;
import java.util.List;

public class Sentence {
    private String text;
    private List<Lexeme> lexemes = new ArrayList<>();

    public Sentence(String text) {
        this.text = text;
        parseLexemes();
    }

    private void parseLexemes() {
        String[] parts = text.split("(?=[\\p{Punct}])|(?<=[\\p{Punct}])");
        for (String part : parts) {
            if (part.trim().isEmpty()) continue;
            if (part.matches("[\\p{Punct}]")) {
                lexemes.add(new Punctuation(part.charAt(0)));
            } else {
                lexemes.add(new Word(part));
            }
        }
    }

    public void removeLongestSubstring(String startStr, String endStr) {
        int startIndex = text.indexOf(startStr);
        int endIndex = text.lastIndexOf(endStr);

        if (startIndex != -1 && endIndex != -1 && startIndex < endIndex) {
            text = text.substring(0, startIndex) + text.substring(endIndex + endStr.length());
            parseLexemes();
        }
    }

    public String getText() {
        return text;
    }
}