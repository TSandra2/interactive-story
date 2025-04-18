package tests.graph;

import graph.GraphAnalyzer;
import book.Paragraph;
import book.TextBook;
import utils.FileResult;
import utils.FileUtils;

import java.util.stream.Stream;

public class GraphAnalyzerTests {
    public static void main(String[] args) {
        FileUtils.open("tests/texts/test.txt", new FileResult() {
            @Override
            public void onSuccess(Stream<String> lines) {
                TextBook book = new TextBook(lines);
                GraphAnalyzer<Paragraph> analyzer = new GraphAnalyzer<>(book.getGraph());

                // Test 1 : Test des degrés sortants pour le premier paragraphe (par exemple, ID 0)
                Paragraph p0 = book.getParagraphById(0);
                int outDegreeP0 = analyzer.getOutDegrees(p0);
                assert outDegreeP0 == 1 : "Le degré sortant du paragraphe 0 doit être 1, mais il est " + outDegreeP0;
                System.out.println("Test 1 : getOutDegrees - OK");

                // Test 2 : Test des degrés entrants pour le paragraphe 1
                Paragraph p1 = book.getParagraphById(1);
                int inDegreeP1 = analyzer.getInDegrees(p1);
                assert inDegreeP1 == 1 : "Le degré entrant du paragraphe 1 doit être 1, mais il est " + inDegreeP1;
                System.out.println("Test 2 : getInDegrees - OK");

                // Test 3 : Test des degrés totaux pour le paragraphe 2
                Paragraph p2 = book.getParagraphById(2);
                int totalDegreeP2 = analyzer.getTotalDegrees(p2);
                assert totalDegreeP2 == 1 : "Le degré total du paragraphe 2 doit être 1, mais il est " + totalDegreeP2;
                System.out.println("Test 3 : getTotalDegrees - OK");

                // Test 4 : Test du degré moyen du graphe
                double averageDegree = analyzer.getAverageDegrees();
                assert averageDegree == 0.9090909090909091 : "Le degré moyen du graphe doit être 0.9090909090909091, mais il est " + averageDegree;
                System.out.println("Test 4 : getAverageDegrees - OK");

                // Test 5 : Test de la densité du graphe
                double density = analyzer.getDensity();                
                assert density == 0.09090909090909091 : "La densité du graphe doit être 0.09090909090909091, mais elle est " + density;
                System.out.println("Test 5 : getDensity - OK");

                // Test 6 : Test de la connexité faible
                boolean isWeaklyConnected = analyzer.isWeaklyConnected();
                assert isWeaklyConnected : "Le graphe doit être faiblement connexe";
                System.out.println("Test 6 : isWeaklyConnected - OK");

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
