package book;

import java.util.*;
import graph.Graph;

/**
 * La classe {@code BookGraph} représente un graphe spécifique
 * dont les nœuds sont des objets {@code Paragraph}.
 *
 * Cette classe hérite de {@code Graph<Paragraph>} et gère deux
 * associations principales :
 * <ul>
 *   <li>Une table de hachage pour accéder rapidement à un paragraphe via son identifiant unique.</li>
 *   <li>Une table de hachage pour grouper les paragraphes selon leur {@code Type}.</li>
 * </ul>
 */
public class BookGraph extends Graph<Paragraph> {

    /**
     * Table de hachage qui associe un identifiant unique à chaque {@code Paragraph}.
     */
    private final Map<Integer, Paragraph> paragraphs;

    /**
     * Table de hachage qui associe un {@code Type} à un ensemble de {@code Paragraph} ayant ce type.
     */
    private final Map<Type, Set<Paragraph>> typeMap;

    /**
     * Construit un nouveau {@code BookGraph} vide.
     */
    public BookGraph() {
        this.paragraphs = new HashMap<>();
        this.typeMap = new HashMap<>();
    }

    /**
     * Ajoute un paragraphe à la fois dans la structure du graphe et dans la table des paragraphes.
     *
     * @param id identifiant unique associé au paragraphe.
     * @param p  le paragraphe à associer.
     */
    public void addParagraph(Integer id, Paragraph p) {
        super.addNode(p);
        paragraphs.put(id, p);
    }

    /**
     * Ajoute un paragraphe à la fois dans la structure du graphe et dans la table des types.
     * <p>
     * Si aucun ensemble de paragraphes n'existe encore pour ce {@code type}, un nouvel ensemble sera créé.
     *
     * @param type le type auquel associer le paragraphe.
     * @param p    le paragraphe à associer.
     */
    public void addParagraph(Type type, Paragraph p) {
        super.addNode(p);
        typeMap.computeIfAbsent(type, k -> new HashSet<>()).add(p);
    }


    /**
     * Récupère un paragraphe en fonction de son identifiant.
     *
     * @param id l'identifiant du paragraphe.
     * @return le paragraphe correspondant à cet identifiant, ou {@code null} si aucun paragraphe n'est associé.
     */
    public Paragraph getParagraph(int id) {
        return this.paragraphs.get(id);
    }

    /**
     * Récupère l'ensemble des paragraphes associés à un type donné.
     *
     * @param type le type recherché.
     * @return un ensemble contenant les paragraphes de ce type,
     * ou {@code null} si aucun paragraphe n'est associé à ce type.
     */
    public Set<Paragraph> getParagraphsOfType(Type type) {
        return this.typeMap.get(type);
    }
}
