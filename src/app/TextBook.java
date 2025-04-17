package app;

import java.util.*;
import java.util.regex.*;
import java.util.stream.*;

import book.*;
import utils.*;

/**
 * Représente un livre interactif construit à partir d’un flux de texte organisé en paragraphes numérotés.
 * <p>
 * Cette classe :
 * <ol>
 *   <li>Parse le flux de lignes pour en extraire titre, introduction et paragraphes.</li>
 *   <li>Construit un {@link BookGraph} où chaque {@link Paragraph} est un nœud.</li>
 *   <li>Relie ces paragraphes par des arcs orientés dès qu'une occurrence de
 *       <code>« rendez-vous au &lt;id&gt; »</code> est détectée.</li>
 *   <li>Permet ensuite de naviguer ou d’analyser ce graphe.</li>
 * </ol>
 */
public class TextBook extends AbstractBook {

    /**
     * Flux de chaînes représentant le texte brut du livre :
     * lignes de titre, introduction, paragraphes numérotés.
     */
    private final Stream<String> lines;

    /**
     * Construit un nouveau {@code TextBook} à partir d'un flux de lignes.
     * Le titre, l'introduction et les paragraphes sont immédiatement extraits
     * et insérés dans le graphe interne.
     *
     * @param lines flux de lignes du livre (ne doit pas être {@code null})
     */
    public TextBook(Stream<String> lines) {
        this.lines = lines;
        this.title = "";
        parserBook();
    }

    /**
     * Analyse et construit le livre sous forme de graphe :
     * <ul>
     *   <li><b>Étape 1</b> : ignore les lignes vides et récupère la première ligne non vide comme titre.</li>
     *   <li><b>Étape 2</b> : lit ligne par ligne jusqu'à rencontrer un numéro,
     *       qui marque le début d'un paragraphe (id).</li>
     *   <li><b>Étape 3</b> : juste après l'id, tente de reconnaître un type {@link Type}.
     *       Si la <b>ligne</b> n'est pas un nom de type valide, on reste en {@code NO_TYPE}
     *       et on inclut la ligne dans le texte du paragraphe.</li>
     *   <li><b>Étape 4</b> : accumule les lignes suivantes dans le contenu du paragraphe
     *       jusqu'au prochain identifiant numérique.</li>
     *   <li><b>Étape 5</b> : chaque paragraphe est ajouté au {@linkplain #graph graphe interne}
     *       via {@link #addParagraphToGraph(BookGraph,int,String,Type)}.</li>
     *   <li><b>Étape 6</b> : une fois tous les paragraphes créés, {@link #createLinkBetweenParagraphe()}
     *       ajoute les arcs en recherchant les motifs « rendez-vous au &lt;id&gt; » dans chaque texte.</li>
     * </ul>
     * <p>
     * À l’issue, le graphe contient tous les nœuds et les arcs orientés définissant la navigation du livre.
     */
    public void parserBook() {
        Iterator<String> iterator = this.lines.iterator();
        StringBuilder content = new StringBuilder();
        int currentId = 0;
        Type currentType = Type.NO_TYPE;
        boolean isFirstLine = true;
        boolean expectedType = false;

        while (iterator.hasNext()) {
            String rawLine = iterator.next();
            String line = rawLine.trim();

            // 1) Titre : première ligne non vide
            if (isFirstLine) {
                this.title = line;
                isFirstLine = false;
                continue;
            }

            // 2) Détection d'un identifiant de paragraphe
            if (StringUtils.isNumber(line)) {
                // Sauvegarde du paragraphe précédent
                if (currentId >= 0 || content.length() > 0) {
                    addParagraphToGraph(this.graph, currentId, content.toString().trim(), currentType);
                }
                currentId    = Integer.parseInt(line);
                currentType  = Type.NO_TYPE;
                content      = new StringBuilder();
                expectedType = true;
                continue;
            }

            // 3) Traitement du type attendu
            if (expectedType) {
                String candidate = line.toUpperCase();
                boolean isTypeEnum = false;
                for (Type t : Type.values()) {
                    if (t.name().equals(candidate)) {
                        currentType   = t;
                        isTypeEnum    = true;
                        break;
                    }
                }
                if (!isTypeEnum) {
                    // Si ce n'est pas un type valide, on l'ajoute au contenu
                    content.append(line).append("\n");
                }
                expectedType = false;
                continue;
            }

            // 4) Ajout au texte du paragraphe courant
            content.append(line).append("\n");
        }

        // 5) Enregistrement du dernier paragraphe
        if (content.length() > 0) {
            addParagraphToGraph(this.graph, currentId, content.toString().trim(), currentType);
        }
        // 6) Création des arcs en fonction des références dans les textes
        createLinkBetweenParagraphe();
    }

    /**
     * Ajoute un paragraphe au {@link BookGraph} interne.
     * <p>
     * Crée une instance de {@link Paragraph} avec l'id, le texte et le type,
     * l'insère dans la table des paragraphes et dans le graphe.
     *
     * @param bookGraph      instance de {@link BookGraph} à peupler
     * @param currentId      identifiant unique du paragraphe
     * @param textParagraph  contenu textuel du paragraphe
     * @param currentType    type de paragraphe (jamais {@code null})
     */
    private void addParagraphToGraph(BookGraph bookGraph,
                                     int currentId,
                                     String textParagraph,
                                     Type currentType) {
        Paragraph paragraph = new Paragraph(currentId, textParagraph, currentType);
        paragraph.setType(currentType);
        bookGraph.addParagraph(currentId, paragraph);
        bookGraph.addNode(paragraph);
    }

    /**
     * Parcourt chaque {@link Paragraph} du graphe pour détecter les références
     * au format « rendez-vous au &lt;id&gt; » (insensible à la casse),
     * puis crée un lien entre le paragraphe courant et le paragraphe de destination.
     * <p>
     * Le motif recherché est défini par l'expression régulière
     * <code>rendez-vous\\s+au\\s+(\\d+)</code>. Si l'id extrait n'existe pas
     * dans la table des paragraphes, l'occurrence est simplement ignorée.
     */
    private void createLinkBetweenParagraphe() {
        Pattern pattern = Pattern.compile("rendez-vous\\s+au\\s+(\\d+)", Pattern.CASE_INSENSITIVE);

        for (Paragraph current : this.graph.getAllNodes()) {
            Matcher matcher = pattern.matcher(current.getText());

            while (matcher.find()) {
                String idString = matcher.group(1);
                try {
                    int destId = Integer.parseInt(idString);
                    Paragraph dest = this.graph.getParagraph(destId);
                    if (dest != null) {
                        this.graph.addEdge(current, dest);
                    }
                } catch (NumberFormatException ex) {
                    // Cet catch est préventif : group(1) correspond toujours à \d+
                    System.err.println(
                        "Référence invalide dans le paragraphe " + current.getId() + " : " + idString);
                }
            }
        }
    }
}
