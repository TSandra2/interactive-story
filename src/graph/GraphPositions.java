package graph;

import algorithm.Position;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Gère l'association entre les nœuds d'un graphe et leurs positions spatiales.
 * Cette classe est utilisée pour le rendu graphique ou toute représentation
 * nécessitant une disposition visuelle des nœuds.
 *
 * @param <E> Le type des nœuds du graphe.
 */
public class GraphPositions<E> {

    // Dictionnaire associant chaque nœud à sa position (x, y, etc.)
    private Map<E, Position> positions;

    /**
     * Initialise une nouvelle instance vide de gestion des positions.
     */
    public GraphPositions(){
        positions = new HashMap<>();
    }

    /**
     * Applique un algorithme de mise en page pour calculer les positions
     * de tous les nœuds d’un graphe donné.
     *
     * @param g      Le graphe dont les positions doivent être calculées.
     * @param layout L’algorithme de mise en page à utiliser.
     */
    public void renderLayout(Graph<E> g, GraphLayout<E> layout){
        this.positions = layout.computeLayout(g);
    }

    /**
     * Retourne l’ensemble des nœuds ayant une position définie.
     *
     * @return Un ensemble des nœuds positionnés.
     */
    public Set<E> getPositions(){
        return positions.keySet();
    }

    /**
     * Récupère la position associée à un nœud donné.
     *
     * @param node Le nœud dont on veut connaître la position.
     * @return La position du nœud, ou {@code null} si aucune position n’a été définie.
     */
    public Position getPosition(E node){
        return this.positions.get(node);
    }

    /**
     * Définit manuellement la position d’un nœud spécifique.
     * Écrase la position précédente si elle existe déjà.
     *
     * @param node     Le nœud concerné.
     * @param position La position à assigner.
     */
    public void addPosition(E node, Position position)
    {
        if (node == null || position == null) {
            throw new IllegalArgumentException("Node and position cannot be null.");
        }
        this.positions.put(node, position);
    }

    /**
     * Supprime la position d'un nœud spécifique.
     *
     * @param node Le nœud dont la position doit être supprimée.
     */
    public void removePosition(E node){
         positions.remove(node);
    }

    /**
     * Modifie la position d’un nœud spécifique.
     * Si la position du nœud existe déjà, elle est remplacée par la nouvelle position.
     *
     * @param node     Le nœud dont la position doit être modifiée.
     * @param position La nouvelle position.
     * @return {@code true} si la position a été modifiée, {@code false} sinon.
     * @throws IllegalArgumentException si le nœud ou la position est {@code null}.
     */
    public boolean setPosition(E node, Position position){
        if (node == null || position == null) {
            throw new IllegalArgumentException("Node and position cannot be null.");
        }

        if(positions.containsKey(node)){
            positions.replace(node, position);
            return true;
        }
        return false;
    }

    /**
     * Vérifie si un nœud a une position associée.
     *
     * @param node Le nœud dont on veut vérifier la présence de la position.
     * @return {@code true} si le nœud a une position, {@code false} sinon.
     */
    public boolean containsPosition(E node){
        return positions.containsKey(node);
    }

    /**
     * Retourne une représentation sous forme de chaîne de caractères de l'ensemble
     * des positions des nœuds dans le graphe.
     *
     * @return Une chaîne décrivant les nœuds et leurs positions associées.
     */
    @Override
    public String toString() {
        StringBuilder res = new StringBuilder();
        for(Map.Entry<E, Position> entry : positions.entrySet()){
            res.append(entry.getKey().toString())
                    .append(": " )
                    .append(entry.getValue().toString())
                    .append('\n');
        }
        return res.toString();
    }
}
