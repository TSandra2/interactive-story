package book;

import java.util.*;

public class BookGraph extends Graph<Paragraph> {

    private Map<Integer, Paragraph> paragraphs;

    public BookGraph(){
        this.paragraphs = new HashMap<>();
    }

    public void addParagraph(Integer id, Paragraph p) {
        this.paragraphs.put(id, p);
    }

    public Map<Integer, Paragraph> getParagraphs() {
        return this.paragraphs;
    }

    public Paragraph getParagraph(Integer id) {
        return this.paragraphs.get(id);
    }

    public String toString() {
        return "Le graph des paragraphes: "+getParagraphs().toString()+"\n";
    }
}
