package book;

import java.util.*;


public abstract class AbstractBook {
    protected String title;
    protected String introduction;
    protected BookGraph graph;

    public AbstractBook(String title, String introduction) {
        this.title = title;
        this.introduction = introduction;
        this.graph = new BookGraph();
    }

    public String getTitle() {
        return title; 
    }

    public String getIntroduction() {
        return this.introduction;
    }

    public Paragraph getParagraph(Integer id) {
        return this.graph.getParagraph(id);
    }

    public BookGraph getGraph() {
        return this.graph;
    }

    public int getParagraphsCount() {
        return this.graph.getParagraphs().size();
    }

    public boolean isEndingParagraph(Paragraph p) {
        return p == null;
    }

    public boolean hasParagraph(Paragraph p) {
        return this.graph.containsNode(p);
    }

    //Renvoie la collection de Paragraphe accessible depuis p en gros les choix qui s'offre à lui
    public Set<Paragraph> getChoicesOf(Paragraph p) {
        return this.graph.getNeighbor(p);
    }
}
