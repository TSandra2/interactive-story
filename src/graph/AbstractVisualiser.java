package graph;

import javax.swing.*;
import java.awt.event.MouseAdapter;

/**
 * Classe abstraite servant de base aux décorateurs de {@link Visualiser}.
 *
 * <p>
 * Cette classe implémente l'interface {@link Visualiser} en déléguant tous les appels
 * à une instance encapsulée de {@code Visualiser}, permettant aux sous-classes
 * de modifier ou enrichir le comportement sans dupliquer le code.
 * </p>
 *
 * @param <E> le type de nœud, qui doit implémenter {@link GraphNode}
 */
public abstract class AbstractVisualiser<E extends GraphNode> extends JPanel implements Visualiser<E> {

    /** Le visualiseur décoré (original) */
    protected final Visualiser<E> visualiser;

    /**
     * Crée un décorateur de visualiseur.
     *
     * @param visualiser le visualiseur à décorer ; ne doit pas être {@code null}
     * @throws IllegalArgumentException si le visualiseur est {@code null}
     */
    public AbstractVisualiser(Visualiser<E> visualiser) {
        if (visualiser == null) {
            throw new IllegalArgumentException("Le visualiseur ne peut pas être null.");
        }
        this.visualiser = visualiser;
    }

    @Override
    public void addMouseMotionListener(MouseAdapter adapter) {
        visualiser.addMouseMotionListener(adapter);
    }

    @Override
    public void addMouseListener(MouseAdapter adapter) {
        visualiser.addMouseListener(adapter);
    }

    @Override
    public void update() {
        visualiser.update();
    }

    @Override
    public GraphPositions<E> getPositions() {
        return visualiser.getPositions();
    }

    @Override
    public int getNodeSize() {
        return visualiser.getNodeSize();
    }

    @Override
    public void setNodeSize(int nodeSize) {
        visualiser.setNodeSize(nodeSize);
    }

    @Override
    public E getNodeAt(int x, int y) {
        return visualiser.getNodeAt(x, y);
    }
}
