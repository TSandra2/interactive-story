package graph;

import algorithm.Position;

import java.awt.*;

/**
 * Classe responsable du rendu graphique d’un graphe dans une interface Java Swing.
 * Elle s’appuie sur les positions des nœuds pour dessiner les arêtes et les nœuds avec styles personnalisables.
 *
 * @param <E> Le type des nœuds à représenter graphiquement, qui doit implémenter {@link GraphNode}.
 */
public class GraphRenderer<E extends GraphNode> {

    /** Apparence graphique personnalisable (couleurs, styles, etc.) */
    private GraphAppearance appearance;

    /** Contient les positions visuelles associées à chaque nœud */
    private GraphPositions<E> positions;

    /** Structure du graphe à représenter */
    private Graph<E> graph;

    /** Diamètre (ou taille) d’un nœud dessiné */
    private int nodeSize;

    /** Épaisseur des traits pour les arêtes */
    private int strokeWidth;

    /** Nœud actuellement sélectionné ou mis en évidence */
    private E focusedNode;


    /**
     * Crée un nouveau moteur de rendu pour un graphe donné.
     *
     * @param graph     Le graphe à afficher.
     * @param positions Les positions des nœuds à utiliser pour le placement visuel.
     */
    public GraphRenderer(Graph<E> graph, GraphPositions<E> positions){
        this.appearance = new GraphAppearance();
        this.positions = positions;
        this.graph = graph;
        strokeWidth = GraphVisualiser.DEFAULT_STOKE_SIZE;
        this.nodeSize = GraphVisualiser.DEFAULT_NODE_SIZE;
    }

    /**
     * Définit une nouvelle configuration d’apparence pour le rendu.
     *
     * @param appearance L'apparence graphique à appliquer.
     */
    public void setAppearance(GraphAppearance appearance) {
        this.appearance = appearance;
    }

    /**
     * Définit l'épaisseur des traits utilisés pour dessiner les arêtes du graphe.
     *
     * @param width L'épaisseur (en pixels) des lignes reliant les nœuds.
     */
    public void setStrokeWidth(int width){
        if (width < 0) {
            throw new IllegalArgumentException("L'épaisseur des traits ne peut pas être négative.");
        }
        this.strokeWidth = width;
    }

    /**
     * Spécifie un nœud qui doit être mis en évidence lors du rendu.
     *
     * @param node Le nœud à mettre en surbrillance.
     */
    public void setFocusedNode(E node){
        this.focusedNode = node;
    }

    /**
     * Met à jour les positions des nœuds du graphe.
     *
     * @param p Nouvelle instance contenant les positions à utiliser.
     */
    public void setPositions(GraphPositions<E> p) {
        this.positions = p;
    }

    /**
     * Modifie la taille utilisée pour dessiner chaque nœud.
     *
     * @param nodeSize Taille (diamètre) en pixels.
     */
    public void setNodeSize(int nodeSize){
        this.nodeSize = nodeSize;
    }

    /**
     * Retourne la taille actuelle des nœuds dans la visualisation.
     * <p>
     *
     * @return La taille du nœud en pixels.
     */
    public int getNodeSize(){return nodeSize;}
    /**
     * Méthode principale de rendu. Dessine tous les nœuds et les arêtes du graphe
     * en respectant les styles et les positions définis.
     *
     * @param gg Le contexte graphique fourni par Swing (ex. {@code paintComponent}).
     */
    public void render(Graphics gg){
        Graphics2D g =(Graphics2D)gg.create();
        g.setFont(new Font("Arial", Font.PLAIN, nodeSize/3));
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setStroke(new BasicStroke(this.strokeWidth));


        for(E node : graph.getAllNodes()){
            Position start = positions.getPosition(node);
            if(start == null) continue;

            for (E child : graph.getChildren(node)) {
                Position end = positions.getPosition(child);
                if (end != null) {
                    g.setColor(appearance.getArcColor());
                    g.drawLine((int)start.getX() + nodeSize/2, (int)start.getY() + nodeSize / 2, (int)end.getX() + nodeSize/2, (int) end.getY() + nodeSize / 2);
                }
            }
        }

        for(E node : graph.getAllNodes()){
            if(!graph.containsNode(node))continue;
            Position position = positions.getPosition(node);
            int x = (int) position.getX();
            int y = (int) position.getY();
            g.setColor(appearance.getNodeStrokeColor());
            g.drawOval(x, y, nodeSize, nodeSize);

            if(focusedNode != null && node == focusedNode){
                g.setColor(appearance.getFocusedNodeColor());
            }
            else if (graph.getChildren(node).contains(focusedNode) || graph.getParents(node).contains(focusedNode)) {
                g.setColor(appearance.getFocusedChildColor());
            }
            else {
                g.setColor(node.getColor());
            }

            g.fillOval(x, y, nodeSize, nodeSize);
            g.setColor(appearance.getTextColor());
            FontMetrics metrics = g.getFontMetrics();
            int width = metrics.charWidth(' ') * node.toNodeString().length();
            int height = metrics.getHeight();
            g.drawString(node.toNodeString(), x + nodeSize/2 - width, y + nodeSize - height);
        }
    }
}
