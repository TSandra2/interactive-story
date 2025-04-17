package app;

import java.util.*;
import java.util.regex.*;
import java.util.stream.*;

import book.*;
import utils.*;

/**
 * La classe TextBook représente un type spécialisé de livre qui étend la classe AbstractBook.
 * Elle analyse le contenu d'un livre à partir d'un flux de lignes, extrait le titre, l'introduction ainsi que les paragraphes
 * et leurs types, et construit un graphe permettant de relier les paragraphes entre eux via des références ("rendez-vous au <id>").
 * 
 * Cette classe contient également une méthode pour naviguer dans le livre de manière intéractive, en permettant à l'utilisateur de choisir les paragraphes 
 * à explorer en fonction des choix disponibles.
 */
public class TextBookIt extends AbstractBook {

    /**
     * Flux contenant les lignes du livre.
     */
    private Stream<String> lines;

    /**
     * Constructeur de la classe TextBook.
     * Initialise le livre avec un flux de lignes, ainsi qu'un titre et une introduction temporaire.
     * Le parsing du contenu est effectué immédiatement après l'initialisation.
     *
     * @param lines        Flux de lignes représentant le contenu du livre.
     */
    public TextBookIt(Stream<String> lines) {
        this.lines = lines;
        this.title = "";
        parserBook();
    }

    /**
     * Méthode pour parser le contenu du livre  en plusieurs étapes:
     * <ol>
     *  <li>Extraction du titre en ignorant les lignes vides au début du fichier.</li>
     *  <li>Extraction de l'introduction jusqu'à rencontrer la première ligne contenant un nombre(identifiant de paragraphe).<li>
     *  <li>Extraction des paragraphes :
     *      chaque paragraphe commence par une ligne contenant un identifiant, suivi d'une ligne contenant le type du paragraphe.
     *      Le texte du paragraphe est celui juste après ces deux lignes, jusqu'a la prochaine ligne contenant un identifiant.
     *      Si le type du paragraphe n'est pas reconnu, il est remplacé par `Type.NO_TYPE`.</li>
     *  <li>Création d'un {@link BookGraph} pour regrouper tous les paragraphes et les relier entre eux via {@link #createLinkBetweenParagraphe()}.</li>
     *  <li>Comptage et affichage du nombre d'occurences de chaque type de paragraphe.</li>
     * </ol>
     */
    public void parserBook() {
        Iterator<String> iterator = this.lines.iterator();
        //BookGraph bookGraph = new BookGraph();
        StringBuilder content = new StringBuilder();
        int currentId = 0;
        Type currentType = Type.NO_TYPE;
        boolean isFirstLine = true;
        boolean expectedType = false;

        while (iterator.hasNext()) {
            String rawLine = iterator.next();
            String line = rawLine.trim();
            
            if(isFirstLine) {
                this.title = line;
                isFirstLine = false;
                continue;
            }

            if(StringUtils.isNumber(line)) {
                if(currentId >= 0 || content.length() > 0) {
                    addParagraphToGraph(this.graph, currentId, content.toString().trim(), currentType);
                }
                currentId = Integer.parseInt(line);
                currentType = Type.NO_TYPE;
                content = new StringBuilder();
                expectedType = true;
                continue;
            } 
            if(expectedType) {
                String candidate = line.toUpperCase();
                boolean isTypeEnum = false;
                
                for(Type t : Type.values()) {
                    if(t.name().equals(candidate)) {
                        currentType = t;
                        isTypeEnum = true;
                        break;
                    }
                }

                if(!isTypeEnum) {
                    content.append(line).append("\n");
                }
                expectedType = false;
                continue;
            }
            
            content.append(line).append("\n");
        }
        if(content.length() > 0) {
            addParagraphToGraph(this.graph, currentId, content.toString().trim(), currentType);
        }
        createLinkBetweenParagraphe();
    }

    private void addParagraphToGraph(BookGraph bookGraph, int currentId, String textParagraph, Type currentType) {
        Paragraph paragraph = new Paragraph(currentId, textParagraph, currentType);
        paragraph.setType(currentType);
        bookGraph.addParagraph(currentId, paragraph);
        bookGraph.addNode(paragraph);
    }

    /**
     * Crée des liens entre les paragraphes, en analysant le texte de chaque paragraphe.
     * <p>
     * Pour chaque paragraphe, si le texte contient une référence au format "rendez-vous au <id>" (insensible à la casse).
     * Si une correspondance est trouvée, elle extrait l'identifiant, récupère le paragraphe de destination,
     * et crée un lien entre le paragraphe courant et le paragraphe de destination.
     * </p> 
     */
    private void createLinkBetweenParagraphe() {
        Pattern pattern = Pattern.compile("rendez-vous\\s+au\\s+(\\d+)", Pattern.CASE_INSENSITIVE);
        for(Paragraph currentParagraph : this.graph.getAllNodes()) {
            
            String currentText = currentParagraph.getText();
            Matcher matcher = pattern.matcher(currentText);

            while(matcher.find()) {
                String idString = matcher.group(1);
                try {
                    int destinationId = Integer.parseInt(idString); 
                    Paragraph destinationParagraph = this.graph.getParagraph(destinationId);

                    if(destinationParagraph != null) {
                        this.graph.addEdge(currentParagraph, destinationParagraph);
                    }
                } catch(NumberFormatException e) {
                    System.err.println("Erreur de format pour l'id: "+idString+" du paragraphe: "+currentParagraph.getId());
                }   
            }
        }
    }
}