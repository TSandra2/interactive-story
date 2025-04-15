package algorithm;

import java.util.*;

import graph.Graph;

/**
 * Classe utilitaire pour effectuer une recherche en largeur (BFS) dans un graphe.
 */
public class BFS {

    /**
     * Effectue une recherche en largeur (BFS) entre deux nœuds dans un graphe.
     *
     * @param <E>    le type des nœuds du graphe
     * @param graph  le graphe dans lequel effectuer la recherche
     * @param start  le nœud de départ
     * @param target le nœud à atteindre
     * @return une liste représentant le plus court chemin (en nombre d’arcs) du nœud de départ
     *         jusqu'au nœud cible, ou une liste vide si aucun chemin n'existe
     */
    public static <E> List<E> bfs(Graph<E> graph, E start, E target) {

        List<E> result = new ArrayList<>();
        LinkedList<List<E>> queue = new LinkedList<>();
        Set<E> visited = new HashSet<>();

        // Initialisation avec le nœud de départ
        queue.add(Collections.singletonList(start));
        visited.add(start);

        while (!queue.isEmpty()) {
            List<E> path = queue.poll();
            E lastNode = path.get(path.size() - 1);

            // Si le nœud cible est trouvé, on retourne le chemin correspondant
            if (lastNode.equals(target)) {
                return path;
            }

            // Exploration des voisins
            for (E neighbor : graph.getChildren(lastNode)) {
                if (!visited.contains(neighbor)) {
                    List<E> newPath = new ArrayList<>(path);
                    newPath.add(neighbor);
                    queue.add(newPath);
                    visited.add(neighbor);
                }
            }
        }

        // Aucun chemin trouvé
        return result;
    }
}