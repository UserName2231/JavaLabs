package lab5;

import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        ArtExhibition exhibition = new ArtExhibition("Шедевры мирового искусства", "10:00 - 18:00");
        
        exhibition.addPainting("Мона Лиза", "Леонардо да Винчи");
        exhibition.addPainting("Звездная ночь", "Винсент Ван Гог");
        exhibition.addPainting("Крик", "Эдвард Мунк");

        System.out.println("Исходная информация:");
        exhibition.displayInfo();

        System.out.println("\nСортировка картин по имени автора (демонстрация анонимного класса):");
        
        exhibition.getPaintings().sort(new Comparator<ArtExhibition.Painting>() {
            @Override
            public int compare(ArtExhibition.Painting p1, ArtExhibition.Painting p2) {
                return p1.getAuthor().compareTo(p2.getAuthor());
            }
        });

        for (ArtExhibition.Painting p : exhibition.getPaintings()) {
            System.out.println("  " + p.getAuthor() + " - " + p.getTitle());
        }
    }
}