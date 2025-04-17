package graph;

import java.awt.*;

/**
 * Représente un nœud dans un graphe avec une valeur textuelle et une couleur associée.
 *
 * <p>Cette interface peut être utilisée pour fournir des informations de base sur un nœud.</p>
 */
public interface GraphNode {

    /**
     * Retourne la valeur (étiquette) associée à ce nœud.
     *
     * @return la valeur textuelle du nœud
     */
    String toNodeString();

    /**
     * Retourne la couleur associée à ce nœud.
     *
     * <p>Note: Il est recommandé de ne pas retourner {@code null}. Si aucune couleur
     * n'est assignée, retourner une couleur par défaut comme {@code Color.BLACK}.</p>
     *
     * @return la couleur du nœud
     */
    Color getColor();
}
