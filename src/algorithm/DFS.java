package algorithm;

import java.util.*;

import graph.Graph;

/**
 * Classe utilitaire pour effectuer une recherche en profondeur (DFS) dans un graphe.
 */
public class DFS {

    /**
     * Effectue une recherche en profondeur (DFS) pour trouver le plus long chemin
     * entre deux nœuds dans un graphe, sans revisiter les nœuds (pas de cycle).
     *
     * @param <E>    le type des nœuds du graphe
     * @param graph  le graphe dans lequel effectuer la recherche
     * @param start  le nœud de départ
     * @param target le nœud cible
     * @return une liste représentant le plus long chemin (en nombre d’arcs) du nœud de départ
     *         jusqu'au nœud cible, ou une liste vide si aucun chemin n'existe
     */
    public static <E> List<E> dfs(Graph<E> graph, E start, E target) {
        Set<E> visited = new HashSet<>();
        List<E> currentPath = new ArrayList<>();
        List<E> longestPath = new ArrayList<>();
        dfsHelper(graph, start, target, visited, currentPath, longestPath);
        return longestPath;
    }

    /**
     * Méthode auxiliaire récursive pour explorer tous les chemins entre deux nœuds
     * et trouver le plus long chemin possible.
     *
     * @param <E>         le type des nœuds du graphe
     * @param graph       le graphe dans lequel effectuer la recherche
     * @param current     le nœud actuellement exploré
     * @param target      le nœud cible
     * @param visited     l'ensemble des nœuds déjà visités pour éviter les cycles
     * @param currentPath la liste représentant le chemin en cours d'exploration
     * @param longestPath la liste représentant le plus long chemin trouvé jusqu'à présent
     */
    private static <E> void dfsHelper(Graph<E> graph, E current, E target, Set<E> visited,
                                      List<E> currentPath, List<E> longestPath) {
        visited.add(current);
        currentPath.add(current);

        // Si on atteint le nœud cible, on vérifie si le chemin est plus long que l’actuel
        if (current.equals(target)) {
            if (currentPath.size() > longestPath.size()) {
                longestPath.clear();
                longestPath.addAll(new ArrayList<>(currentPath));
            }
        } else {
            // Sinon, on explore tous les voisins non visités
            for (E neighbor : graph.getChildren(current)) {
                if (!visited.contains(neighbor)) {
                    dfsHelper(graph, neighbor, target, visited, currentPath, longestPath);
                }
            }
        }

        // Backtracking : on enlève le nœud actuel et on le marque comme non visité
        currentPath.remove(currentPath.size() - 1);
        visited.remove(current);
    }
}