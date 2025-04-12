package book;
import java.util.*;

public class Graph<E> {
    private Map<E, Set<E>> fromTo;
    private Map<E, Set<E>> toFrom;

    public Graph() {
        this.fromTo = new LinkedHashMap<>(); //je vais à
        this.toFrom = new HashMap<>(); //je viens de
    }

    public Map<E, Set<E>> getFromTo() {
        return this.fromTo;
    }

    public Map<E, Set<E>> getToFrom() {
        return this.toFrom;
    }

    public void addNode(E node) {
        this.fromTo.putIfAbsent(node, new HashSet<>()); //On ajoute le paragraphe(noeud) au graphe avec une liste vide d'arcs
        this.toFrom.putIfAbsent(node, new HashSet<>());
    }

    public void addEdge(E from, E to) {
        addNode(from);
        addNode(to);
        
        this.fromTo.get(from).add(to);
        this.toFrom.get(to).add(from);
    }

    public Set<E> getNeighbor(E node) {
        Set<E> neighbor = this.fromTo.get(node); //On récupère les voisins du noeud p
        if(neighbor == null) {
            return new HashSet<>();
        }
        return neighbor;
    }
    public Set<E> getParents(E node) {
        Set<E> parents = this.toFrom.get(node);
        return parents;
    }

    public int getSize() {
        return fromTo.size();
    }

    public boolean containsNode(E node) {
        return this.fromTo.containsKey(node);
    }

    public E getRootNode() {
        for(E node : this.fromTo.keySet()) {
            if(!toFrom.containsKey(node) || toFrom.get(node).isEmpty()) {
                return node;
            }
        }
        return null;
    }

    public Set<E> getNodes() {
        return fromTo.keySet();
    }
}