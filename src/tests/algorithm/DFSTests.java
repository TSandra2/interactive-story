package tests.algorithm;

import algorithm.*;
import graph.Graph;

import java.util.List;

public class DFSTests {
    public static void main(String[] args) {
        Graph<Integer> g = new Graph<>();
        g.addEdge(1, 2);
        g.addEdge(1, 3);
        g.addEdge(1, 8);
        g.addEdge(2, 6);
        g.addEdge(3, 4);
        g.addEdge(3, 5);
        g.addEdge(3, 7);
        g.addEdge(7, 8);
        g.addEdge(7, 9);
        g.addEdge(8, 11);
        g.addEdge(9, 10);
        g.addEdge(10, 11);
        g.addEdge(10, 12);
        g.addEdge(11, 12);

        // Test 1: Vérifier le chemin de 1 à 6
        List<Integer> path_1 = DFS.dfs(g, 1, 6);
        assert path_1.contains(1) && path_1.contains(6) : "Le chemin doit contenir les nœuds 1 et 6, mais vous avez " + path_1;
        System.out.println("Test 1: Chemin valide : OK");

        // Test 2: Vérifier le chemin de 1 à 8
        List<Integer> path_2 = DFS.dfs(g, 1, 8);
        assert path_2.contains(1) && path_2.contains(8) : "Le chemin doit contenir les nœuds 1 et 8, mais vous avez " + path_2;
        System.out.println("Test 2: Chemin valide : OK");

        // Test 3: Vérifier le chemin de 3 à 11
        List<Integer> path_3 = DFS.dfs(g, 3, 11);
        assert path_3.contains(3) && path_3.contains(11) : "Le chemin doit contenir les nœuds 3 et 11, mais vous avez " + path_3;
        System.out.println("Test 3: Chemin valide : OK");

        // Test 4: Vérifier qu'il n'y a pas de chemin de 1 à 13 (noeud inexistant)
        List<Integer> path_4 = DFS.dfs(g, 1, 13);
        assert path_4.isEmpty() : "Il ne devrait pas y avoir de chemin de 1 à 13, mais vous avez " + path_4;
        System.out.println("Test 4: Aucun chemin : OK");

        // Test 5: Vérifier qu'il n'y a pas de chemin de 8 à 1
        List<Integer> path_5 = DFS.dfs(g, 8, 1);
        assert path_5.isEmpty() : "Il ne devrait pas y avoir de chemin de 8 à 1, mais vous avez " + path_5;
        System.out.println("Test 5: Aucun chemin : OK");

        System.out.println("Tous les tests ont réussi !");
    }
}
