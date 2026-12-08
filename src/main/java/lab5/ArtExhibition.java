package lab5;

import java.util.ArrayList;
import java.util.List;

public class ArtExhibition {
    private String exhibitionName;
    private String exhibitionTime;
    private List<Painting> paintings = new ArrayList<>();

    public ArtExhibition(String exhibitionName, String exhibitionTime) {
        this.exhibitionName = exhibitionName;
        this.exhibitionTime = exhibitionTime;
    }

    public void addPainting(String title, String author) {
        paintings.add(new Painting(title, author));
    }

    public void displayInfo() {
        System.out.println("Выставка: " + exhibitionName + " (Время: " + exhibitionTime + ")");
        for (Painting p : paintings) {
            System.out.println("  Картина: " + p.title + ", Автор: " + p.author);
        }
    }

    public List<Painting> getPaintings() {
        return paintings;
    }

    public class Painting {
        private String title;
        private String author;

        public Painting(String title, String author) {
            this.title = title;
            this.author = author;
        }

        public String getTitle() { return title; }
        public String getAuthor() { return author; }
    }
}