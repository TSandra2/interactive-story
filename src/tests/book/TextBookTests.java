package tests.book;

import book.Paragraph;
import book.TextBook;
import utils.FileResult;
import utils.FileUtils;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TextBookTests {
    public static void main(String[] args) {

        String paragraph_0 = "Une nuit sombre tombe sur la cité.\n" +
                "Les ruelles sont calmes, mais dangereuses.\n" +
                "(rendez-vous au 1)";

        String paragraph_10 = "Vous avez survécu à toutes les épreuves.\n" +
                "Le royaume est sauvé… pour l’instant.";

        FileUtils.open("tests/texts/test.txt", new FileResult() {
            @Override
            public void onSuccess(Stream<String> lines) {
                TextBook book = new TextBook(lines);

                // Test 1 : Titre
                assert book.getTitle() != null : "Le titre ne doit pas être nul";
                assert book.getTitle().equals("L'Ombre des Royaumes") : "Le titre du livre est incorrect";
                System.out.println("Test 1 : Le titre - OK");

                // Test 2 : Nombre de paragraphes
                int count = book.getParagraphCount();
                assert count == 11 : "Le livre doit contenir exactement 11 paragraphes, actuellement il y en a " + count + ".";
                System.out.println("Test 2 : Nombre de paragraphes - OK");

                // Test 3 : Récupération d’un paragraphe
                Paragraph p0 = book.getParagraphById(0);
                assert p0 != null : "Le paragraphe 0 doit exister";
                assert p0.getText().trim().equals(paragraph_0) : "Le paragraphe 0 ne correspond pas au bon paragraphe";
                System.out.println("Test 3 : getParagraphById - OK");

                // Test 4 : Récupération d’un paragraphe
                Paragraph p10 = book.getParagraphById(10);
                assert p10 != null : "Le paragraphe 10 doit exister";
                assert p10.getText().trim().equals(paragraph_10) : "Le paragraphe 10 ne correspond pas au bon paragraphe";
                System.out.println("Test 4 : getParagraphById - OK");

                // Test 5 : hasParagraph
                assert book.hasParagraph(p10) : "hasParagraph devrait retourner true";
                System.out.println("Test 5 : hasParagraph - OK");

                // Test 6 : getChoicesOf
                Set<Paragraph> choices = book.getChoicesOf(p0);
                List<Integer> expectedIds = List.of(1); // ou plus selon les liens
                List<Integer> actualIds = choices.stream().map(Paragraph::getId).collect(Collectors.toList());

                assert actualIds.size() == expectedIds.size() : "Le nombre de choix est incorrect";

                for (int id : expectedIds) {
                    assert actualIds.contains(id) : "Le paragraphe 0 devrait mener à " + id;
                }
                System.out.println("Test 6 : getChoicesOf - OK");

                // Test 7 : isEndingParagraph (vérifie qu’un paragraphe est une fin)
                Paragraph p2 = book.getParagraphById(2);
                assert book.isEndingParagraph(p2) : "Ce paragraphe devrait être une fin";
                System.out.println("Test 7 : isEndingParagraph - OK");

                // Test 8 : isEndingParagraph (vérifie qu’un paragraphe n’est pas une fin)
                assert !book.isEndingParagraph(p0) : "Ce paragraphe ne devrait pas être une fin";
                System.out.println("Test 8 : isEndingParagraph - OK");

                // Test 9 : Structure du graphe
                assert book.getGraph().getGraphSize() == book.getParagraphCount() : "Le graphe doit contenir tous les paragraphes";
                System.out.println("Test 9 : Structure du graphe - OK");

                System.out.println("Tous les tests ont réussi !");
            }

            @Override
            public void onFail(Exception error) {
                System.out.println("Le fichier n’a pas été trouvé :(");
                error.printStackTrace();
            }
        });
    }
}
