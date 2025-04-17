package graph;

import java.awt.*;

/**
 * Représente les paramètres d'apparence graphique utilisés pour personnaliser
 * le rendu d'un graphe : couleurs des nœuds, des arêtes, du texte, et des éléments focalisés.
 */
public class GraphAppearance {
    /** Couleur de remplissage des nœuds */
    private Color nodeColor;

    /** Couleur du contour des nœuds */
    private Color nodeStrokeColor;

    /** Couleur des arêtes entre les nœuds */
    private Color arcColor;

    /** Couleur de fond de l’arrière-plan */
    private Color backgroundColor;

    /** Couleur du texte affiché dans les nœuds */
    private Color textColor;

    /** Couleur du nœud actuellement sélectionné ou focalisé */
    private Color focusedNodeColor;

    /** Couleur des nœuds parents du nœud focalisé */
    private Color focusedParentColor;

    /** Couleur des nœuds enfants du nœud focalisé */
    private Color focusedChildColor;

    /**
     * Initialise l'apparence graphique avec des couleurs par défaut.
     */
    public GraphAppearance(){
        nodeColor = new Color(211, 211, 211); // Light Gray for nodes
        nodeStrokeColor = new Color(169, 169, 169); // Dark Gray for stroke
        arcColor = new Color(70, 130, 180); // Steel Blue for arcs
        backgroundColor = new Color(245, 245, 245); // Light Off-White for background
        textColor = Color.BLACK; // Black for text
        focusedNodeColor = new Color(144, 238, 144); // Light Green for focused node
        focusedParentColor = new Color(135, 206, 235); // Light Blue for parent nodes
        focusedChildColor = new Color(255, 182, 193); // Light Red for child nodes
    }

    /** @return La couleur des nœuds */
    public Color getNodeColor() {
        return nodeColor;
    }

    /** @param nodeColor Nouvelle couleur de remplissage des nœuds */
    public void setNodeColor(Color nodeColor) {
        if (nodeColor == null) {
            throw new IllegalArgumentException("nodeColor ne doit pas être nul");
        }
        this.nodeColor = nodeColor;
    }

    /** @return La couleur du contour des nœuds */
    public Color getNodeStrokeColor() {
        return nodeStrokeColor;
    }

    /** @param nodeStrokeColor Nouvelle couleur du contour des nœuds */
    public void setNodeStrokeColor(Color nodeStrokeColor) {
        if (nodeStrokeColor == null) {
            throw new IllegalArgumentException("nodeStrokeColor ne doit pas être nul");
        }
        this.nodeStrokeColor = nodeStrokeColor;
    }

    /** @return La couleur des arêtes */
    public Color getArcColor() {
        return arcColor;
    }

    /** @param arcColor Nouvelle couleur pour les arêtes */
    public void setArcColor(Color arcColor) {
        if (arcColor == null) {
            throw new IllegalArgumentException("arcColor ne doit pas être nul");
        }
        this.arcColor = arcColor;
    }

    /** @return La couleur de fond */
    public Color getBackgroundColor() {
        return backgroundColor;
    }

    /** @param backgroundColor Nouvelle couleur de fond */
    public void setBackgroundColor(Color backgroundColor) {
        if (backgroundColor == null) {
            throw new IllegalArgumentException("backgroundColor ne doit pas être nul");
        }
        this.backgroundColor = backgroundColor;
    }

    /** @return La couleur du texte dans les nœuds */
    public Color getTextColor() {
        return textColor;
    }

    /** @param textColor Nouvelle couleur du texte */
    public void setTextColor(Color textColor) {
        if (textColor == null) {
            throw new IllegalArgumentException("textColor ne doit pas être nul");
        }
        this.textColor = textColor;
    }

    /** @return La couleur du nœud focalisé */
    public Color getFocusedNodeColor() {
        return focusedNodeColor;
    }

    /** @param focusedNodeColor Nouvelle couleur pour le nœud focalisé */
    public void setFocusedNodeColor(Color focusedNodeColor) {
        if (focusedNodeColor == null) {
            throw new IllegalArgumentException("focusedNodeColor ne doit pas être nul");
        }
        this.focusedNodeColor = focusedNodeColor;
    }

    /** @return La couleur des nœuds parents du nœud focalisé */
    public Color getFocusedParentColor() {
        return focusedParentColor;
    }

    /** @param focusedParentColor Nouvelle couleur des nœuds parents */
    public void setFocusedParentColor(Color focusedParentColor) {
        if (focusedParentColor == null) {
            throw new IllegalArgumentException("focusedParentColor ne doit pas être nul");
        }
        this.focusedParentColor = focusedParentColor;
    }

    /** @return La couleur des enfants du nœud focalisé */
    public Color getFocusedChildColor() {
        return focusedChildColor;
    }

    /** @param focusedChildColor Nouvelle couleur des nœuds enfants */
    public void setFocusedChildColor(Color focusedChildColor) {
        if (focusedChildColor == null) {
            throw new IllegalArgumentException("focusedChildColor ne doit pas être nul");
        }
        this.focusedChildColor = focusedChildColor;
    }

}
