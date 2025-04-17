package graph;

import java.awt.event.MouseAdapter;

/**
 * Interface définissant un contrat pour les composants capables de représenter ou enrichir
 * une visualisation interactive de graphe.
 *
 * <p>
 * Cette interface fournit les méthodes nécessaires pour manipuler des comportements
 * visuels ou interactifs (ajout d'écouteurs,
 * gestion des positions des nœuds, etc.).
 * </p>
 *
 * <p>
 * Elle est notamment utilisée dans un contexte de décorateur, où plusieurs objets peuvent
 * se composer pour enrichir une visualisation de base (par exemple : rendre les nœuds
 * déplaçables, interactifs, etc.).
 * </p>
 *
 * @param <E> Le type de nœud manipulé, typiquement une classe implémentant {@link GraphNode}.
 */
public interface Visualiser<E>{
    /**
     * Ajoute un écouteur pour détecter les mouvements de la souris dans la visualisation.
     *
     * @param adapter L'adaptateur d'événements de souris à ajouter pour suivre les mouvements de la souris.
     */
    void addMouseMotionListener(MouseAdapter adapter);

    /**
     * Ajoute un écouteur de clic souris à la visualisation.
     *
     * @param adapter l'adaptateur de souris à ajouter
     */
    void addMouseListener(MouseAdapter adapter);

    /**
     * Redessine ou met à jour la visualisation graphique.
     * <p>
     * Cette méthode est typiquement appelée lorsqu’une modification affecte l’affichage,
     * comme un déplacement de nœud.
     * </p>
     */
    void update();

    /**
     * Retourne les positions spatiales associées aux nœuds du graphe.
     *
     * @return Un objet {@link GraphPositions} contenant les coordonnées des nœuds.
     */
    GraphPositions<E> getPositions();

    /**
     * Retourne la taille des nœuds actuellement utilisée dans la visualisation.
     *
     * @return La taille des nœuds en pixels.
     */
    int getNodeSize();

    /**
     * Définit la taille visuelle des nœuds dans la visualisation.
     *
     * @param nodeSize La nouvelle taille des nœuds, en pixels.
     */
    void setNodeSize(int nodeSize);

    /**
     * Retourne le nœud situé à la position (x, y) dans la visualisation.
     *
     * @param x La coordonnée horizontale en pixels.
     * @param y La coordonnée verticale en pixels.
     * @return Le nœud à ces coordonnées, ou {@code null} s’il n’y en a pas.
     */
    E getNodeAt(int x, int y);
}
