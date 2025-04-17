package graph;

import algorithm.Position;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Un décorateur de {@link Visualiser} qui permet de rendre les nœuds du graphe déplaçables
 * par glisser-déposer à la souris.
 *
 * <p>Cette classe étend {@link JPanel} et permet d'interagir avec un visualiseur de graphe
 * en rendant les nœuds déplaçables. Lorsqu'un nœud est cliqué et maintenu, il peut être déplacé
 * à l'aide de la souris. Ce déplacement est reflété en temps réel dans la visualisation.</p>
 *
 * @param <E> le type de nœud, qui doit implémenter {@link GraphNode}
 */
public class DraggableVisualiser<E extends GraphNode> extends AbstractVisualiser<E>{


    /** Décalage du nœud pour gérer son mouvement */
    private double offsetX, offsetY;

    /** Nœud actuellement en train d'être déplacé */
    private E draggingNode;

    /** Positions des nœuds dans la visualisation */
    private final GraphPositions<E> positions;


    /**
     * Crée un nouveau {@code DraggableVisualiser} à partir d'un {@link Visualiser} donné.
     *
     * <p>Ce décorateur transforme un visualiseur standard en un visualiseur interactif
     * où les nœuds peuvent être déplacés via la souris.</p>
     *
     * @param visualizer le visualiseur à décorer ; ne doit pas être {@code null}
     * @throws RuntimeException si le visualiseur est {@code null}
     */

    public DraggableVisualiser(Visualiser<E> visualizer) {
        super(visualizer);

        this.positions = this.visualiser.getPositions();

        add((Component) visualizer, BorderLayout.CENTER);

        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                draggingNode = getNodeAt(e.getX(), e.getY());
                if (draggingNode != null) {
                    offsetX = e.getX() - positions.getPosition(draggingNode).getX();
                    offsetY = e.getY() - positions.getPosition(draggingNode).getY();
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                draggingNode = null;
            }
        });

        this.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if (draggingNode != null) {
                    double newX = e.getX() - offsetX;
                    double newY = e.getY() - offsetY;

                    positions.addPosition(draggingNode, new Position(newX, newY));
                    SwingUtilities.invokeLater(() -> update());
                }
            }
        });
    }
}
