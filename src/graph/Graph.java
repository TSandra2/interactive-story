package graph;
import java.util.*;

/**
 * Une structure de données de graphe générique qui stocke des nœuds et leurs arêtes orientées.
 * 
 * Le graphe utilise deux maps pour une consultation rapide :
 *    fromTo — associe chaque nœud à ses enfants (arêtes sortantes)
 *    toFrom — associe chaque nœud à ses parents (arêtes entrantes)
 *
 * @param <E> le type des éléments (nœuds) stockés dans le graphe.
 */

public class Graph<E> {
    private Map<E, Set<E>> fromTo;  
    private Map<E, Set<E>> toFrom;
    private E root; 

    /**
     * Construit un graphe vide.
     */
    public Graph() {
        this.fromTo = new HashMap<>();
        this.toFrom = new HashMap<>();
    }

    /**
    * Ajoute un nœud au graphe s'il n'existe pas déjà.
    *
    * @param node le nœud à ajouter.
    */
    public void addNode(E node) {
        if (node == null) return;
        if(this.root == null){
            this.root = node;
        }
       
        this.fromTo.putIfAbsent(node, new HashSet<>());
        this.toFrom.putIfAbsent(node, new HashSet<>());
    }

    /**
     * Ajoute une arête orientée du nœud {node} vers {edge}.
     * Si les nœuds n'existent pas, ils seront créés automatiquement.
     *
     * @param node le nœud source.
     * @param edge le nœud destination.
    */

    public void addEdge(E node, E edge) {
        if (node == null || edge == null) return;
        addNode(node);
        addNode(edge);

        this.fromTo.get(node).add(edge);
        this.toFrom.get(edge).add(node);
    }

    /**
     * Vérifie si un nœud existe dans le graphe.
     * @param node le nœud à vérifier.
     * @return {true} si le nœud existe, {false} sinon.
    */

    public boolean containsNode(E node) {
        return this.fromTo.containsKey(node);
    }

    /**
     * Retourne l'ensemble des enfants connectés depuis un nœud donné.
     *
     * @param node le nœud dont on veut récupérer les enfants.
     * @return un ensemble d'enfants ou un ensemble vide si aucun.
    */

    public Set<E> getChildren(E node) {
        return this.fromTo.getOrDefault(node, new HashSet<>());
    }

    /**
     * Retourne l'ensemble des parents qui pointent vers un nœud donné.
     *
     * @param node le nœud dont on veut récupérer les parents.
     * @return un ensemble de parents ou un ensemble vide si aucun.
    */

    public Set<E> getParents(E node) {
        return this.toFrom.getOrDefault(node, new HashSet<>());
    }


    /**
    * Retourne le nombre total de nœuds dans le graphe.
    *
    * @return le nombre de nœuds.
    */

    public int getGraphSize() {
        return this.fromTo.size();
    }


    /**
     * Retourne l'ensemble de tous les nœuds présents dans le graphe.
     *
     * @return un ensemble contenant tous les nœuds.
    */

    public Set<E> getAllNodes() {
        return this.fromTo.keySet();
    }


     /**
     * Supprime un nœud et toutes ses connexions (parents et enfants).
     * @param node le nœud à supprimer.
     */
    public void removeNode(E node) {
        if (node == null) return;

        for (Set<E> parent : toFrom.values()) {
            parent.remove(node);
        }

 
        for (Set<E> children : fromTo.values()) {
            children.remove(node);
        }

        fromTo.remove(node);
        toFrom.remove(node);
        
    }

    /**
     * Retourne le nœud racine de la structure.
     *
     * @return le nœud racine de type {@code E}.
     */
    public E getRootNode() {
         return root;
    }

    /**
     * Retourne une représentation textuelle de l'objet.
     * Cette méthode construit une chaîne de caractères listant
     * chaque clé et sa valeur associée dans la collection {@code fromTo}.
     *
     * @return une chaîne représentant l'état de la structure sous forme lisible.
    */    
    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        for (E key: fromTo.keySet()){
            builder.append(key.toString()).append(": ").append(this.fromTo.get(key)).append(System.lineSeparator());
        }
        return builder.toString();
    }

}
