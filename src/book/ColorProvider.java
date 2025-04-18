package book;

import java.awt.Color;


/**
 * Fournisseur de couleurs basé sur le type de paragraphe ou des couleurs personnalisées.
 * Cette classe permet de gérer l'attribution de couleurs aux paragraphes d'un livre.
 */
public class ColorProvider {


    /**
     * Retourne la couleur par défaut associée à un type spécifique de paragraphe.
     * Les couleurs sont associées en fonction du type de paragraphe comme suit :
     * - NARRATIF : #202f3d
     * - CHOIX : #8e44ad
     * - COMBAT : #610c0c
     * - ENIGME : #07162c
     * - VICTOIRE : #27ae60
     * - MAGIE : #b01c84
     * - AVENTURE : #e67e22
     * - SURVIE : #556b2f
     * - HORREUR : #2c0d0d
     * - MORT : #f20a0a
     * Par défaut, la couleur retournée est blanche (Color.WHITE).
     *
     * @param type Le type de paragraphe pour lequel la couleur doit être retournée.
     * @return La couleur associée au type du paragraphe.
     */
    public static Color getColorForType(Type type) {
        switch (type) {
            case NARRATIF:
                return Color.decode("#202f3d");
            case CHOIX:
                return Color.decode("#8e44ad");
            case COMBAT:
                return Color.decode("#610c0c");
            case ENIGME:
                return Color.decode("#07162c");
            case VICTOIRE:
                return Color.decode("#27ae60");
            case MAGIE:
                return Color.decode("#b01c84");
            case AVENTURE:
                return Color.decode("#e67e22");
            case SURVIE:
                return Color.decode("#556b2f");
            case HORREUR:
                return Color.decode("#2c0d0d");
            case MORT:
                return Color.decode("#f20a0a");
            default:
                return Color.WHITE;
        }
    }
}
