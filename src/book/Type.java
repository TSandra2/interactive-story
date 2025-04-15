package book;

/**
 * Enumération des différents types de paragraphes possibles dans un livre interactif.
 */
public enum Type {
    NO_TYPE,
    NARRATIF,   // Décrire l'environnement ou raconter l'histoire
    CHOIX,      // Les paragraphes qui offrent des options
    COMBAT,     // Les parties de conflits
    ENIGME,     // Paragraphe présentant des énigmes à résoudre
    VICTOIRE,   // Marque la fin heureuse d'une aventure
    MAGIE,      // Paragraphe présentant des potions et des éléments magiques
    AVENTURE,   // Exploration ou quête principale
    SURVIE,     // Situations de survie
    HORREUR,    // Ambiance d'horreur ou de peur
    MORT;       // Paragraphe marquant la fin tragique de l'aventure

    /**
     * Retourne le nom du type sous forme de texte lisible.
     *
     * @return le nom du type sous forme de chaîne de caractères.
     */
    public String getType() {
        return this.name();
    }
}
