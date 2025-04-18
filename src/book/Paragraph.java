package book;

import java.awt.Color;
import java.util.*;
import graph.GraphNode;

/**
 * Représente un paragraphe d'un livre, identifié par un identifiant unique,
 * un texte et un type.
 */
public class Paragraph implements GraphNode{

    /**
     * Le contenu textuel du paragraphe.
     */
    private String text;

    /**
     * L'identifiant unique du paragraphe.
     */
    private  int id;

    /**
     * Le type associé au paragraphe.
     */
    private Type type;

     /**
     * Construit un paragraphe avec un identifiant et un texte.
     * Le type est initialisé à NO_TYPE.
     *
     * @param id    l'identifiant unique du paragraphe.
     * @param text  le contenu textuel du paragraphe.
     */
    public Paragraph(int id, String text) {
        this(id, text, Type.NO_TYPE);
    }

    /**
     * Construit un paragraphe avec un identifiant, un texte et un type spécifié.
     *
     * @param id    l'identifiant unique du paragraphe.
     * @param text  le contenu textuel du paragraphe.
     * @param type  le type associé au paragraphe.
     */
    public Paragraph(int id, String text, Type type) {
        this.text = text;
        this.id = id;
        this.type = type;
    }



     /**
     * Définit l'identifiant du paragraphe.
     *
     * @param id l'identifiant unique à attribuer.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Retourne l'identifiant unique du paragraphe.
     *
     * @return l'identifiant du paragraphe.
     */
    public int getId() {
        return id;
    }

     /**
     * Modifie le texte du paragraphe.
     *
     * @param text  le nouveau texte à assigner.
     */
    public void setText(String text) {
        this.text = text;
    }

    /**
     * Retourne le texte du paragraphe.
     *
     * @return le contenu textuel du paragraphe.
     */
    public String getText() {
        return text;
    }



    /**
     * Modifie le type du paragraphe.
     *
     * @param type  le type à affecter.
     */
    public void setType(Type type) {
        this.type = type;
    }

    /**
     * Retourne le type du paragraphe.
     *
     * @return le type du paragraphe.
     */
    public Type getType() {
        return this.type;
    }
 
    /**
     * Vérifie l'égalité entre ce paragraphe et un autre objet.
     * Deux paragraphes sont considérés égaux s'ils partagent le même id , texte et le meme type .
     *
     * @param obj l'objet à comparer.
     * @return true si les paragraphes sont égaux, sinon false.
     */
    @Override
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Paragraph)) {
            return false;
        }
        Paragraph other = (Paragraph) obj;
        return this.id == other.id && this.text.equals(other.getText()) && this.type == other.type;


    }

    /**
     * Retourne le code de hachage du paragraphe.
     * Le code de hachage est basé sur le texte et le type.
     *
     * @return le code de hachage du paragraphe.
     */
    @Override
    public int hashCode() {
        return Objects.hash(id , text, type);
    }

    /**
     * Retourne une représentation textuelle du paragraphe.
     *
     * @return le texte du paragraphe.
     */
    @Override
    public String toString() {
        return this.text;
    }

    /**
     * Retourne une chaîne représentant l'identifiant du paragraphe.
     *
     * @return l'identifiant du paragraphe sous forme de chaîne de caractères.
     */
     @Override
    public String toNodeString() {
        return String.valueOf(this.id);
    }

    /**
     * Retourne la couleur associée au paragraphe en fonction de son type.
     *
     * @return la couleur correspondant au type du paragraphe.
     */
     @Override
    public Color getColor() {
         switch (type) {
            case NARRATIF :
                return Color.decode("#202f3d");
            case CHOIX :
                return Color.decode("#8e44ad");
            case COMBAT :
                return Color.decode("#610c0c");
            case ENIGME :
                return Color.decode("#07162c");
            case VICTOIRE :
                return Color.decode("#27ae60");
            case MAGIE :
                return Color.decode("#b01c84");
            case AVENTURE :
                return Color.decode("#e67e22");
            case SURVIE :
                return Color.decode("#556b2f");
            case HORREUR :
                return Color.decode("#2c0d0d");
            case MORT :
                return Color.decode("#f20a0a");
            default :
                return Color.WHITE;
        }
    }
    
}
