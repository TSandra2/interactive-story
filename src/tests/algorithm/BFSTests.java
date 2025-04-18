package tests.algorithm;

import algorithm.BFS;
import graph.Graph;

import java.util.List;

public class BFSTests {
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


        List<Integer> path_1 = BFS.bfs(g, 1, 6);
        assert path_1.equals(List.of(1, 2, 6)) : "Ce n'est pas le plus court chemin: " + path_1;
        System.out.println("Test 1: Chemin court : OK");

        List<Integer> path_2 = BFS.bfs(g, 1, 8);
        assert path_2.equals(List.of(1, 8)) : "Ce n'est pas le plus court chemin: " + path_2;
        System.out.println("Test 2: Chemin court : OK");

        List<Integer> path_3 = BFS.bfs(g, 3, 11);
        assert path_3.equals(List.of(3, 7, 8, 11)) : "Ce n'est pas le plus court chemin: " + path_3;
        System.out.println("Test 3: Chemin court : OK");

        List<Integer> path_4 = BFS.bfs(g, 7, 12);
        assert path_4.size() == 4 : "Le plus court chemin est de taille 4, la votre est de taille " + path_4.size();
        System.out.println("Test 4: Chemins multiples : OK");

        List<Integer> path_5 = BFS.bfs(g, 1, 13);
        assert path_5.isEmpty() : "Chemin impossible mais vous avez " + path_5;
        System.out.println("Test 5: Aucun chemin : OK");

        List<Integer> path_6 = BFS.bfs(g, 8, 1);
        assert path_6.isEmpty() : "Chemin impossible mais vous avez " + path_6;
        System.out.println("Test 6: Aucun chemin : OK");

        System.out.println("\nTous les tests sont passés avec succès !");

    }
}
