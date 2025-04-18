package book;

import java.util.*;

/**
 * Classe abstraite représentant la structure de base d'un livre interactif.
 * Un livre est composé de paragraphes connectés sous forme de graphe {@code BookGraph},
 * ce qui permet d'organiser les choix ou les transitions entre les différentes sections.
 */
public abstract class AbstractBook {

    /**
     * Le graphe qui stocke les paragraphes et leurs relations (chemins possibles).
     */
    protected final BookGraph graph;

    /**
     * Le titre du livre.
     */
    protected String title;

    /**
     * Construit un {@code AbstractBook} sans titre initial,
     * en créant une nouvelle instance de {@code BookGraph} pour stocker les paragraphes.
     */
    public AbstractBook() {
        this.graph = new BookGraph();
    }

    /**
     * Définit le titre du livre.
     *
     * @param title le titre à assigner.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Retourne le titre du livre.
     *
     * @return le titre du livre.
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * Récupère un paragraphe à partir de son identifiant.
     *
     * @param id l'identifiant du paragraphe recherché.
     * @return le paragraphe correspondant, ou {@code null} s'il n'existe pas.
     */
    public Paragraph getParagraphById(int id) {
        return graph.getParagraph(id);
    }

    /**
     * Retourne le graphe associé à ce livre.
     *
     * @return le graphe {@code BookGraph} contenant les paragraphes et leurs relations.
     */
    public BookGraph getGraph() {
        return this.graph;
    }

    /**
     * Retourne le nombre total de paragraphes présents dans le livre.
     *
     * @return le nombre de paragraphes.
     */
    public int getParagraphCount() {
        return graph.getGraphSize();
    }

    /**
     * Vérifie si le paragraphe spécifié est une fin,
     * c'est-à-dire s'il ne possède aucun paragraphe enfant.
     *
     * @param p le paragraphe à vérifier.
     * @return {@code true} si le paragraphe est une fin, sinon {@code false}.
     */
    public boolean isEndingParagraph(Paragraph p) {
        return graph.getChildren(p).isEmpty();
    }

    /**
     * Vérifie si le paragraphe spécifié existe dans le graphe.
     *
     * @param p le paragraphe à tester.
     * @return {@code true} si le paragraphe existe dans le livre, sinon {@code false}.
     */
    public boolean hasParagraph(Paragraph p) {
        return this.graph.containsNode(p);
    }

    /**
     * Récupère la liste des paragraphes accessibles depuis le paragraphe spécifié.
     *
     * @param p le paragraphe source.
     * @return un ensemble de paragraphes enfants, ou un ensemble vide
     *         si aucun enfant n'existe.
     */
    public Set<Paragraph> getChoicesOf(Paragraph p) {
        return this.graph.getChildren(p);
    }
}
