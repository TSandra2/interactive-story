package book;

import java.util.*;

import algorithm.*;
import graph.*;

/**
 * Analyses et opérations utiles pour un graphe de Paragraphes.
 * <p>
 * Hérite de GraphAnalyzer pour fournir des méthodes
 * spécifiquement conçues pour manipuler les Paragraphes
 * d'un BookGraph.
 */
public class ParagraphAnalyzer extends GraphAnalyzer<Paragraph> {
    /**
     * Crée un analyseur de Paragraphes à partir d'un graphe.
     *
     * @param graph le graphe contenant des Paragraphs
     */
    public ParagraphAnalyzer(BookGraph graph) {
        super(graph);
    }

    /**
     * Compte combien de fois chaque type de paragraphe apparaît dans le graphe.
     *
     * @return une map associant chaque Type au nombre d'occurrences
     */
    public Map<Type, Integer> getCountType() {
        Map<Type, Integer> countType = new HashMap<>();
        for(Paragraph paragraph : this.graph.getAllNodes()) {
            countType.put(paragraph.getType(), countType.getOrDefault(paragraph.getType(), 0) + 1);
        }
        return countType;
    }

    /**
     * Trouve le chemin le plus court entre deux Paragraphs.
     * Utilise un parcours en largeur (BFS).
     *
     * @param start le paragraphe de départ
     * @param end   le paragraphe d'arrivée
     * @return la liste des Paragraphs du chemin, ou une liste vide si aucun chemin
     */
    public List<Paragraph> shortestPath(Paragraph start, Paragraph end) {
        return BFS.bfs(graph, start, end);
    }

    /**
     * Trouve un chemin de longueur maximale entre deux Paragraphs.
     * Utilise un parcours en profondeur (DFS) pour explorer les chemins.
     *
     * @param start le paragraphe de départ
     * @param end   le paragraphe d'arrivée
     * @return la liste des Paragraphs du chemin le plus long trouvé,
     *         ou une liste vide si aucun chemin
     */
    public List<Paragraph> longuestPath(Paragraph start, Paragraph end) {
        return DFS.dfs(graph, start, end);
    }

    /**
     * Cherche le plus court chemin depuis un départ jusqu'à
     * n'importe quel paragraphe d'un type donné.
     *
     * @param start      le paragraphe de départ
     * @param targetType le type de paragraphe recherché
     * @return la liste des Paragraphs du plus court chemin trouvé,
     *         ou une liste vide si aucun chemin
     */
    public List<Paragraph> findShortestPathToType(Paragraph start, Type targetType) {
        List<Paragraph> shortestPath = null;
    
        for (Paragraph paragraph : graph.getAllNodes()) {
            if (paragraph.getType() == targetType) {
                List<Paragraph> path = BFS.bfs(graph, start, paragraph);
                if (!path.isEmpty()) {
                    if (shortestPath == null || path.size() < shortestPath.size()) {
                        shortestPath = path;
                    }
                }
            }
        }
        return (shortestPath != null) ? shortestPath : new ArrayList<>();
    }

    /**
     * Compte tous les chemins simples menant d’un paragraphe de départ
     * à un paragraphe dont le type est égal à <code>targetType</code>.
     *
     * <p>Cette méthode utilise un parcours en profondeur (DFS) pour explorer
     * chaque chemin possible sans repasser deux fois par le même paragraphe :</p>
     * <ol>
     *   <li>On démarre à <code>start</code> et on maintient un ensemble <code>visited</code>
     *       des paragraphes déjà rencontrés dans le chemin courant.</li>
     *   <li>Si le paragraphe courant a déjà été visité, on arrête cette branche (on retourne 0).</li>
     *   <li>On marque le paragraphe comme visité.</li>
     *   <li>Si son type est <code>targetType</code>, on a trouvé un chemin valide : on enlève
     *       la marque de visite (backtracking) et on retourne 1.</li>
     *   <li>Sinon, on parcourt chacun de ses enfants et on appelle récursivement
     *       <code>countPathsRec</code>, en cumulant les résultats.</li>
     *   <li>Après avoir exploré tous les enfants, on enlève la marque de visite
     *       (backtracking) et on retourne la somme des chemins trouvés.</li>
     * </ol>
     *
     * @param start      le paragraphe de départ pour la recherche
     * @param targetType le type de paragraphe qu’on cherche à atteindre
     * @return le nombre total de chemins simples aboutissant à un paragraphe de type <code>targetType</code>
     */
    public int countPathsToType(Paragraph start, Type targetType) {
        Set<Paragraph> visited = new HashSet<>();
        return countPathsRec(start, targetType, visited);
    }

    // méthode récursive interne pour compter les chemins simples
    private int countPathsRec(Paragraph current, Type targetType, Set<Paragraph> visited) {
        if (!visited.add(current)) {
            return 0; // déjà visité , pour éviter les boucles.
        }
        if (current.getType() == targetType) {
            visited.remove(current);
            return 1; // chemin trouvé
        }
        int total = 0;
        for (Paragraph child : graph.getChildren(current)) {
            total += countPathsRec(child, targetType, visited);
        }
        visited.remove(current);
        return total;
    }
}
