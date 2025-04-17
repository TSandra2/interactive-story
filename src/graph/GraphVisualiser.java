package graph;

import algorithm.Position;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.util.Objects;

/**
 * Classe représentant un visualiseur graphique pour un graphe. Cette classe permet d'afficher un graphe
 * avec ses nœuds et ses arcs, et de gérer l'interaction avec l'utilisateur.
 *
 * @param <E> le type de nœud, qui doit implémenter l'interface {@link GraphNode}.
 */
public class GraphVisualiser <E extends GraphNode> extends JPanel implements Visualiser<E>{
    public static final int DEFAULT_STOKE_SIZE = 2;
    public static final int DEFAULT_NODE_SIZE = 60;

    private int nodeSize;
    private GraphRenderer<E> renderer;
    private GraphPositions<E> positions;

    /**
     * Constructeur qui initialise un nouveau visualiseur de graphe.
     *
     * @param graph Le graphe à afficher, ne doit pas être {@code null}.
     * @param layout Le layout pour disposer les nœuds du graphe, ne doit pas être {@code null}.
     * @throws IllegalArgumentException si le graphe ou le layout est {@code null}.
     */
    public GraphVisualiser(Graph<E> graph, GraphLayout<E> layout, GraphRenderer<E> renderer){
        Objects.requireNonNull(graph, "Le graph ne doit pas etre nul");
        GraphLayout<E> layoutChecked = Objects.requireNonNull(layout, "Le layout ne doit pas etre nul");
        this.renderer = renderer;
        this.nodeSize = renderer.getNodeSize();

        addMouseListener(new GraphMouseController<>(this));
        setupGraph(graph, layoutChecked);
    }


    /**
     * Configure la visualisation du graphe avec les positions des nœuds calculées à partir du layout.
     *
     * @param g Le graphe à visualiser.
     * @param layout Le layout utilisé pour positionner les nœuds.
     */
    private void setupGraph(Graph<E> g, GraphLayout<E> layout){
        positions = new GraphPositions<>();
        positions.renderLayout(g, layout);
        renderer = new GraphRenderer<>(g, positions);
        renderer.setNodeSize(nodeSize);
    }

    /**
     * Met à jour le nœud qui est actuellement focalisé (mis en évidence).
     *
     * @param node Le nœud à focaliser.
     */
    public void setFocusedNode(E node){
        renderer.setFocusedNode(node);
    }

    /**c
     * Vérifie si un point (x, y) est à l'intérieur des limites d'un nœud donné.
     *
     * @param position La position du nœud.
     * @param x La coordonnée x du point à vérifier.
     * @param y La coordonnée y du point à vérifier.
     * @return {@code true} si le point est à l'intérieur du nœud, {@code false} sinon.
     */
    private boolean isInside(Position position, int x, int y){
        return position.getX() <= x &&  x <= position.getX() + nodeSize &&
                position.getY() <= y &&  y <= position.getY() + nodeSize;
    }

    /**
     * Permet de définir l'apparence du visualiseur, par exemple, les couleurs des nœuds et des arcs.
     *
     * @param appearance L'apparence à appliquer.
     */
    public void setAppearance(GraphAppearance appearance) {
        this.setBackground(appearance.getBackgroundColor());
        this.renderer.setAppearance(appearance);
    }

    /**
     * Met à jour les positions des nœuds dans la visualisation.
     *
     * @param positions Les nouvelles positions des nœuds.
     */
    public void setPositions(GraphPositions<E> positions){
        this.positions = positions;
        renderer.setPositions(positions);
        repaint();
    }

    /**
     * Redessine le composant graphique, ce qui est fait lorsque le graphe est mis à jour.
     *
     * @param gg L'objet {@link Graphics} utilisé pour dessiner le graphe.
     */
    @Override
    protected void paintComponent(Graphics gg) {
        super.paintComponent(gg);
        renderer.render(gg);
    }

    @Override
    public void addMouseMotionListener(MouseAdapter adapter) {
        super.addMouseMotionListener(adapter);
    }

    @Override
    public void addMouseListener(MouseAdapter adapter) {
        super.addMouseListener(adapter);
    }

    @Override
    public void update() {
        super.repaint();
    }

    @Override
    public int getNodeSize(){
        return this.nodeSize;
    }

    @Override
    public GraphPositions<E> getPositions(){
        return this.positions;
    }

    @Override
    public E getNodeAt(int x, int y){
        for(E node : positions.getPositions()){
            Position position = positions.getPosition(node);
            if (isInside(position, x, y)){
                return node;
            }
        }
        return null;
    }

    @Override
    public void setNodeSize(int size){
        nodeSize = size;
        renderer.setNodeSize(size);
        repaint();
    }
}
