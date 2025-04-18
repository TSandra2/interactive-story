package graph;

import java.util.HashSet;
import java.util.Set;

/**
 * Fournit des méthodes d'analyse générale pour un graphe générique.
 * <p>
 * Cette classe permet de calculer des métriques de base sur un graphe orienté,
 * comme les degrés des noeuds, la densité et la connexité faible.
 *
 * @param <E> le type des noeuds du graphe
 */
public class GraphAnalyzer<E> {
    /**
     * Le graphe analysé.
    */
    protected final Graph<E> graph;

    public GraphAnalyzer(Graph<E> graph) {
        this.graph = graph;
    }

    /**
     * Retourne le graphe associé à cet analyseur.
     *
     * @return le graphe analysé
     */
    public Graph<E> getGraph() {
        return this.graph;
    }

    /**
     * Calcule le nombre d'arcs sortants (degrés sortant) d'un noeud.
     *
     * @param node le noeud dont on veut connaître le degré sortant
     * @return le nombre d'enfants directs de ce noeud
     */
    public int getOutDegrees(E node) {
        return this.graph.getChildren(node).size();
    }

    /**
     * Calcule le nombre d'arcs entrants (degrés entrant) d'un noeud.
     *
     * @param node le noeud dont on veut connaître le degré entrant
     * @return le nombre de parents directs de ce noeud
     */
    public int getInDegrees(E node) {
        return this.graph.getParents(node).size();
    }

    /**
     * Calcule le degré total (entrant + sortant) d'un noeud.
     *
     * @param node le noeud cible
     * @return la somme des degrés entrant et sortant
     */
    public int getTotalDegrees(E node) {
        return getOutDegrees(node) + getInDegrees(node);
    }

    /**
     * Calcule le degré moyen du graphe,
     * c'est-à-dire la moyenne des degrés sortants de tous les noeuds.
     *
     * @return le degré moyen, ou 0 si le graphe est vide
     */
    public double getAverageDegrees() {
        Set<E> sommets = this.graph.getAllNodes();
        int totalArcs = 0;

        for(E node : sommets) {
            totalArcs += getOutDegrees(node);
        }
        return (sommets.isEmpty()) ? 0 : (double) totalArcs / sommets.size(); 
    }

    /**
     * Calcule la densité du graphe orienté,
     * définie comme le rapport du nombre d'arcs existants
     * sur le nombre d'arcs possibles (n × (n-1)).
     *
     * @return la densité du graphe, ou 0 si le graphe est vide
     */
    public double getDensity() {
        Set<E> sommets = this.graph.getAllNodes();
        int nbSommet = sommets.size();

        if(nbSommet<=0) {return 0;}

        int nbArcs = 0;
        for(E node : sommets) {
            nbArcs += getOutDegrees(node);
        }
        return (sommets.isEmpty()) ? 0 : (double) nbArcs / (nbSommet * (nbSommet - 1));
    }

    /**
     * Vérifie si le graphe est faiblement connexe.
     * <p>
     * Un graphe orienté est dit "faiblement connexe" s’il devient connexe lorsqu’on
     * ignore le sens des arcs. Cela signifie que si l’on considère les arêtes
     * comme non orientées, il existe un chemin (dans au moins un sens) entre
     * chaque paire de noeuds.
     * <p>
     * Cette méthode effectue une exploration en profondeur (DFS) depuis un noeud arbitraire,
     * en parcourant à la fois les enfants (arcs sortants) et les parents (arcs entrants).
     * Si tous les noeuds sont atteignables de cette manière, alors le graphe est
     * faiblement connexe.
     *
     * @return true si le graphe est faiblement connexe ou vide (aucun noeud), false sinon
     */
    public boolean isWeaklyConnected() {
        Set<E> allNodes = this.graph.getAllNodes();

        if(allNodes.isEmpty()) {return true;}

        E startNode = allNodes.iterator().next();
        Set<E> visited = new HashSet<>();
        dfsUndirected(startNode, visited);

        return visited.size() == allNodes.size();
    }

    /**
     * Méthode récursive interne qui effectue une exploration en profondeur (DFS) à partir d'un noeud donné.
     * <p>
     * Cette méthode est utilisée pour explorer l'ensemble des noeuds atteignables à partir
     * d'un noeud de départ, en considérant le graphe comme non orienté. Elle visite donc
     * à la fois les enfants (noeuds atteints via des arcs sortants) et les parents
     * (noeuds atteints via des arcs entrants). Chaque noeud est visité une seule fois grâce
     * à l'ensemble {@code visited} qui mémorise les noeuds déjà explorés. Si un noeud
     * est déjà présent dans cet ensemble, il est ignoré.
     * Cette approche permet de simuler une exploration dans un graphe non orienté afin
     * de vérifier la connexité faible.
     *
     * @param node    le noeud courant à partir duquel l'exploration est effectuée
     * @param visited l'ensemble des noeuds déjà visités pour éviter les cycles et répétitions
     */
    private void dfsUndirected(E node, Set<E> visited) {
        if(!visited.add(node)){return;}

        for(E child : this.graph.getChildren(node)) {
            dfsUndirected(child, visited);
        }

        for(E parent : this.graph.getParents(node)) {
            dfsUndirected(parent, visited);
        }
    }
}
