package graph;

import algorithm.Position;

import java.util.Map;

/**
 * Une interface représentant une stratégie de disposition (layout) pour un graphe.
 *
 * <p>Implémente cette interface pour définir comment les nœuds d'un graphe doivent être
 * positionnés dans un espace.</p>
 *
 * @param <E> le type des éléments (nœuds) contenus dans le graphe
 */
public interface GraphLayout<E> {
    /**
     * Calcule la disposition spatiale des nœuds d'un graphe.
     *
     * @param graph le graphe pour lequel calculer la disposition
     * @return une map associant chaque nœud à une position (coordonnées) dans l'espace
     */
    Map<E, Position> computeLayout(Graph<E> graph);
}
