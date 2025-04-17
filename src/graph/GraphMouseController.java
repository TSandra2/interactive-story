package graph;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Contrôleur de souris pour la visualisation du graphe.
 *
 * Cette classe permet de gérer les interactions utilisateur à la souris.
 * Lors d'un clic, elle détecte le nœud situé sous le curseur et le définit comme nœud focalisé
 * dans le visualiseur du graphe, ce qui déclenche un rafraîchissement de l'affichage.
 *
 * @param <E> Le type de nœud du graphe, qui doit implémenter {@link GraphNode}.
 */
public class GraphMouseController<E extends GraphNode> extends MouseAdapter {

    /** Référence vers le visualiseur de graphe associé */
    private final GraphVisualiser<E> visualiser;

    /**
     * Crée un contrôleur de souris lié à un visualiseur de graphe.
     *
     * @param visualiser Le composant responsable de l'affichage du graphe.
     */
    public GraphMouseController(GraphVisualiser<E> visualiser){
        if (visualiser == null) {
            throw new IllegalArgumentException("Le visualiseur ne doit pas être nul.");
        }
        this.visualiser = visualiser;
    }

    /**
     * Gère l'événement de clic de souris.
     * Si un nœud est détecté à la position du clic, il devient le nœud focalisé.
     *
     * @param e L'événement de la souris.
     */
    @Override
    public void mousePressed(MouseEvent e) {
        E node = visualiser.getNodeAt(e.getX(), e.getY());

        visualiser.setFocusedNode(node);
        visualiser.repaint();
    }
}
