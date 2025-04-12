package book;

public class Paragraph {
    private int id;
    private String text;
    private Type type;

    public Paragraph(int id, String text, Type type) {
        this.id = id;
        this.text = text;
        this.type = type;
    }

    public Paragraph(int id, String text) {
        this(id, text, Type.NO_TYPE);
    }

    public String getText() {
        return text;
    }

    public int getId() {
        return id;
    }

    public Type getType() {
        return type;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setType(Type type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "Paragraphe "+getId()+"( "+type+" ) : "+getText();
    }
    
}