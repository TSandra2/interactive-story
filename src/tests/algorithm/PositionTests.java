package tests.algorithm;

import algorithm.Position;

public class PositionTests {
    public static void main(String[] args) {

        Position p1 = new Position();
        assert p1.getX() == 0 && p1.getY() == 0
                : "Test 1 échoué  : Position par défaut attendue (0, 0), obtenu (" + p1.getX() + ", " + p1.getY() + ")";
        System.out.println("Test 1: Position initiale par défaut : OK");

        Position p2 = new Position(3, -1);
        assert p2.getX() == 3 && p2.getY() == -1
                : "Test 2 échoué : Position attendue (3, -1), obtenu (" + p2.getX() + ", " + p2.getY() + ")";
        System.out.println("Test 2: Constructeur avec paramètres : OK");

        Position p3 = p2.add(new Position(-3, 1));
        assert p3.getX() == 0 && p3.getY() == 0
                : "Test 3 échoué : Après addition, position attendue (0, 0), obtenu (" + p3.getX() + ", " + p3.getY() + ")";
        System.out.println("Test 3: Addition de positions : OK");

        Position p4 = p2.subtract(new Position(-4, -3));
        assert p4.getX() == 7 && p4.getY() == 2
                : "Test 4 échoué : Après soustraction, position attendue (7, 2), obtenu (" + p4.getX() + ", " + p4.getY() + ")";
        System.out.println("Test 4: Soustraction de positions : OK");

        Position p5 = p4.multiply(new Position(2, 4));
        assert p5.getX() == 14 && p5.getY() == 8
                : "Test 5 échoué : Après la multiplication, position attendue (14, 8), obtenu (" + p5.getX() + ", " + p5.getY() + ")";
        System.out.println("Test 5: Multiplication de positions : OK");

        Position p6 = p5.divide(new Position(2, 4));
        assert p6.getX() == 7 && p6.getY() == 2
                : "Test 6 échoue : Après la division, position attendue (7, 2), obtenu (" + p6.getX() + ", " + p6.getY() + ")";
        System.out.println("Test 6: Division de positions : OK");

        try {
            p5.divide(new Position(0, 4)); // Division par zéro sur l'axe X
            assert false : "Test 7 échoué : La division par 0 sur l'axe X aurait dû provoquer une ArithmeticException";
        } catch (ArithmeticException e) {
            System.out.println("Test 7: Division par 0 sur X détectée : OK");
        }
        System.out.println("\nTous les tests sont passés avec succès !");


    }
}
