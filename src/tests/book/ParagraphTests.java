package tests.book;

import book.Paragraph;
import book.Type;

import java.awt.*;

public class ParagraphTests {
    public static void main(String[] args) {

        // Test 1 : Création d'un paragraphe
        Paragraph p1 = new Paragraph(1, "Paragraphe un", Type.NO_TYPE);
        assert p1.getId() == 1 && p1.getText().equals("Paragraphe un") && p1.getType() == Type.NO_TYPE :
                "Test 1 échoué ❌ : Le paragraphe est mal initialisé";
        System.out.println("✅ Test 1 : Création d'un paragraphe");

        // Test 2 : Accesseurs par défaut
        Paragraph p2 = new Paragraph(2, "Paragraphe deux", Type.NO_TYPE);
        assert p2.getId() == 2 : "Test 2 échoué ❌ : getId doit retourner 2";
        assert p2.getText().equals("Paragraphe deux") : "Test 2 échoué ❌ : getText doit retourner le contenu du paragraphe";
        assert p2.getType() == Type.NO_TYPE : "Test 2 échoué ❌ : getType doit retourner NO_TYPE par défaut";
        System.out.println("✅ Test 2 : Accesseurs par défaut");

        // Test 3 : Mutateurs (modification du texte et du type)
        Paragraph p3 = new Paragraph(3, "Paragraphe trois", Type.MAGIE);
        p3.setText("Paragraphe modifié");
        p3.setType(Type.MAGIE);
        assert p3.getText().equals("Paragraphe modifié") : "Test 3 échoué ❌ : getText n'a pas retourné le contenu attendu";
        assert p3.getType() == Type.MAGIE : "Test 3 échoué ❌ : getType ne retourne pas le résultat attendu (MAGIE)";
        System.out.println("✅ Test 3 : Mutateurs");

        // Test 4 : Égalité entre deux Paragraphs avec même id, texte et type
        Paragraph p4 = new Paragraph(3, "Paragraphe modifié", Type.MAGIE);
        assert p3.equals(p4) : "Test 4 échoué ❌ : Deux Paragraphs avec même id, texte et type doivent être égaux";
        assert p3.hashCode() == p4.hashCode() : "Test 4 échoué ❌ : Deux Paragraphs égaux doivent avoir le même hashCode";
        System.out.println("✅ Test 4 : Égalité entre Paragraphs");

        // Test 5 : Inégalité entre deux Paragraphs avec texte ou type différents
        Paragraph p5 = new Paragraph(5, "Texte différent", Type.MAGIE);
        Paragraph p6 = new Paragraph(6, "Paragraphe modifié", Type.CHOIX);
        assert !p3.equals(p5) : "Test 5 échoué ❌ : Paragraphs avec texte différent ne doivent pas être égaux";
        assert !p3.equals(p6) : "Test 5 échoué ❌ : Paragraphs avec type différent ne doivent pas être égaux";
        System.out.println("✅ Test 5 : Inégalité entre Paragraphs");

        // Test 6 : Méthodes toString et toNodeString
        assert p1.toString().equals("Paragraphe un") : "Test 6 échoué ❌ : toString doit retourner le texte";
        assert p1.toNodeString().equals("1") : "Test 6 échoué ❌ : toNodeString doit retourner l'id sous forme de chaîne";
        System.out.println("✅ Test 6 : toString et toNodeString");

        // Test 7 : Couleur selon le type
        assert new Paragraph(10, "Texte", Type.NARRATIF).getColor().equals(Color.decode("#202f3d")): "Test 7 échoué ❌ : Couleur pour NARRATIF incorrecte";
        assert new Paragraph(11, "Texte", Type.CHOIX).getColor().equals(Color.decode("#8e44ad")): "Test 7 échoué ❌ : Couleur pour CHOIX incorrecte";
        assert new Paragraph(6, "Texte", Type.COMBAT).getColor().equals(Color.decode("#610c0c")): "Test 7 échoué ❌ : Couleur pour COMBAT incorrecte";
        assert new Paragraph(12, "Texte", Type.ENIGME).getColor().equals(Color.decode("#07162c")): "Test 7 échoué ❌ : Couleur pour ENIGME incorrecte";
        assert new Paragraph(13, "Texte", Type.VICTOIRE).getColor().equals(Color.decode("#27ae60")): "Test 7 échoué ❌ : Couleur pour VICTOIRE incorrecte";
        assert new Paragraph(5, "Texte", Type.MAGIE).getColor().equals(Color.decode("#b01c84")): "Test 7 échoué ❌ : Couleur pour MAGIE incorrecte";
        assert new Paragraph(14, "Texte", Type.AVENTURE).getColor().equals(Color.decode("#e67e22")): "Test 7 échoué ❌ : Couleur pour AVENTURE incorrecte";
        assert new Paragraph(15, "Texte", Type.SURVIE).getColor().equals(Color.decode("#556b2f")): "Test 7 échoué ❌ : Couleur pour SURVIE incorrecte";
        assert new Paragraph(8, "Texte", Type.HORREUR).getColor().equals(Color.decode("#2c0d0d")): "Test 7 échoué ❌ : Couleur pour HORREUR incorrecte";
        assert new Paragraph(7, "Texte", Type.MORT).getColor().equals(Color.decode("#f20a0a")): "Test 7 échoué ❌ : Couleur pour MORT incorrecte"; 
        assert new Paragraph(9, "Texte", Type.NO_TYPE).getColor().equals(Color.WHITE): "Test 7 échoué ❌ : Couleur pour NO_TYPE incorrecte";
        System.out.println("✅ Test 7 : Couleur par type");

        System.out.println("\nTous les tests sont passés avec succès !");
    }
}
