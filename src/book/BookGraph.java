package book;
import java.util.*;

import graph.Graph;

/**
 * La classe {@code BookGraph} représente un graphe spécifique 
 * dont les nœuds sont des Paragraphe.
 * 
 * Elle hérite de la classe {@code Graphe<Paragraphe>} et gère une
 * association entre des identifiants (entiers) et des paragraphes,
 * permettant un accès direct par ID.
 */

public class BookGraph extends Graph<Paragraph>{

     /**
     * Table de hachage qui associe un identifiant unique à chaque  Paragraphe.
     */
    private final Map<Integer, Paragraph> paragraphs;

    /**
     * Construit un nouveau BookGraph vide.
     */
    public BookGraph(){
        this.paragraphs = new HashMap<>();
    }    

     /**
     * Ajoute une association entre un identifiant et un Paragraphe dans la table des paragraphes.
     * 
     * @param id identifiant unique du paragraphe.
     * @param p  le paragraphe à associer.
     */

    public void addParagraph (Integer id  , Paragraph p){
        super.addNode(p);
        paragraphs.put(id, p);   
    }

    /**
     * Ajoute une association entre un identifiant et un Paragraphe dans la table des paragraphes.
     * 
     * Cette méthode permet d'ajouter un paragraphe à la structure du graphe, en associant un identifiant
     * unique à ce paragraphe. Le paragraphe est également ajouté au graphe via la méthode héritée
     * {@link Graph#addNode(Object)} pour être géré dans le contexte global du graphe.
     *
     * @param id l'identifiant unique du paragraphe.
     * @param p  le paragraphe à associer. Ce paragraphe est ajouté au graphe et à la table des paragraphes.
     */
    public Paragraph getParagraph(int id){
        return this.paragraphs.get(id);
    } 
}