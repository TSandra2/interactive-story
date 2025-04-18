package tests.book;

import book.BookGraph;
import book.Paragraph;
import book.Type;

public class BookGraphTests {

    public static void main(String[] args) {
        BookGraph book = new BookGraph();

        // Test 1 : Ajout et récupération par ID
        Paragraph p1 = new Paragraph(1, "Texte");
        book.addParagraph(1, p1);
        assert book.getParagraph(1) == p1 : "Test 1 échoué : Le paragraphe 1 n'est pas correctement récupéré";
        System.out.println("Test 1 : Ajout et récupération d’un paragraphe par ID - OK");

        // Test 2 : Présence dans le graphe
        assert book.containsNode(p1) : "Test 2 échoué : Le paragraphe devrait être présent dans le graphe";
        System.out.println("Test 2 : Paragraphe bien ajouté au graphe - OK");

        // Test 3 : Ajout de type
        Paragraph p2 = new Paragraph(2, "Paragraphe de type CHOIX", Type.CHOIX);
        book.addParagraph(Type.CHOIX, p2);
        assert book.getParagraphsOfType(Type.CHOIX).contains(p2) : "Test 3 échoué: Le paragraphe n'a pas été ajouté au type CHOIX";
        System.out.println("Test 3 : Ajout d’un paragraphe par type - OK");

        // Test 4 : Ajout d’arêtes entre paragraphes
        Paragraph p3 = new Paragraph(3, "Paragraphe 3");
        Paragraph p4 = new Paragraph(4, "Paragraphe 4");
        book.addParagraph(2, p3);
        book.addParagraph(3, p4);
        book.addEdge(p3, p4);
        assert book.getChildren(p3).contains(p4) : "Test 4 échoué : L’arête entre p3 et p4 n'existe pas";
        System.out.println("Test 4 : Ajout d’arête entre paragraphes - OK");

        // Test 5 : ID inexistant
        assert book.getParagraph(99) == null : "Test 5 échoué : Un ID inconnu ne doit rien retourner";
        System.out.println("Test 5 : ID inconnu retourne null - OK");

        // Test 6 : Type inexistant
        assert book.getParagraphsOfType(Type.MAGIE) == null : "Test 6 échoué : Un type non ajouté doit retourner null";
        System.out.println("Test 6 : Type non ajouté retourne null - OK");

        System.out.println("\nTous les tests sont passés avec succès !");
    }
}
