package tests.book;

import book.*;
import utils.FileResult;
import utils.FileUtils;

import java.util.*;

public class ParagraphAnalyzerTests {
    public static void main(String[] args) {
        FileUtils.open("tests/texts/test.txt", new FileResult() {
            @Override
            public void onSuccess(java.util.stream.Stream<String> lines) {
                TextBook book = new TextBook(lines);
                BookGraph graph = book.getGraph();
                ParagraphAnalyzer analyzer = new ParagraphAnalyzer(graph);

                // Test 1 : getCountType
                Map<Type, Integer> counts = analyzer.getCountType();
                int total = counts.values().stream().mapToInt(Integer::intValue).sum();
                assert total == book.getParagraphCount() : "Le total des paragraphes par type doit être égal au nombre de paragraphes";
                System.out.println("Test 1 : getCountType : OK");

                // Test 2 : shortestPath (exemple entre p1 et p10)
                Paragraph p1 = book.getParagraphById(1); 
                Paragraph p10 = book.getParagraphById(10);
                List<Paragraph> shortest = analyzer.shortestPath(p1, p10);
                assert shortest != null : "Le chemin le plus court ne doit pas être nul";
                assert shortest.get(0).equals(p1) && shortest.get(shortest.size() - 1).equals(p10) : "Le chemin doit aller de p1 à p10";
                System.out.println("Test 2 : shortestPath : OK");

                // Test 3 : longuestPath
                List<Paragraph> longuest = analyzer.longuestPath(p1, p10);
                assert longuest != null : "Le plus long chemin ne doit pas être nul";
                assert longuest.get(0).equals(p1) && longuest.get(longuest.size() - 1).equals(p10) : "Le chemin doit aller de p1 à p10";
                assert longuest.size() >= shortest.size() : "Le chemin le plus long doit être au moins aussi long que le plus court";
                System.out.println("Test 3 : longuestPath : OK");

                // Test 4 : findShortestPathToType
                List<Paragraph> toVictory = analyzer.findShortestPathToType(p1, Type.VICTOIRE);  // On cherche un chemin vers le type "VICTOIRE"
                assert toVictory != null : "Le chemin vers un paragraphe VICTOIRE ne doit pas être nul";
                assert !toVictory.isEmpty() : "Il doit exister un chemin vers un paragraphe VICTOIRE";
                assert toVictory.get(0).equals(p1) : "Le chemin doit commencer par p1";
                assert toVictory.get(toVictory.size() - 1).getType() == Type.VICTOIRE : "Le chemin doit se terminer sur un paragraphe de type VICTOIRE";
                System.out.println("Test 4 : findShortestPathToType : OK");

                // Test 5 : countPathsToType
                int pathCount = analyzer.countPathsToType(p1, Type.VICTOIRE);  // Vérifier le nombre de chemins vers "VICTOIRE"
                assert pathCount > 0 : "Il doit exister au moins un chemin vers VICTOIRE";
                System.out.println("Test 5 : countPathsToType : OK");

                System.out.println("Tous les tests de ParagraphAnalyzer ont réussi !");
            }

            @Override
            public void onFail(Exception error) {
                System.out.println("Erreur lors de la lecture du fichier :(");
                error.printStackTrace();
            }
        });
    }
}
