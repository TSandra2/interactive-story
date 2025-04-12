package book;

import java.util.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * La classe TextBook représente un type spécialisé de livre qui étend la classe AbstractBook.
 * Elle analyse le contenu d'un livre à partir d'un flux de lignes, extrait le titre, l'introduction ainsi que les paragraphes
 * et leurs types, et construit un graphe permettant de relier les paragraphes entre eux via des références ("rendez-vous au <id>").
 * 
 * Cette classe contient également une méthode pour naviguer dans le livre de manière intéractive, en permettant à l'utilisateur de choisir les paragraphes 
 * à explorer en fonction des choix disponibles.
 */
public class TextBook extends AbstractBook {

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
     * @param title        Titre temporaire du livre.
     * @param introduction Introduction temporaire du livre.
     */
    public TextBook(Stream<String> lines, String title, String introduction) {
        super("Titre temporaire", "Introduction temporaire");
        this.lines = lines;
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
        List<String> fullcontent = this.lines.collect(Collectors.toList());
        Map<Type, Integer> typeCount = new HashMap<>();
        
        // Extraction du titre (première ligne non vide)
        int index = 0; 
        while(index < fullcontent.size() && fullcontent.get(index).trim().isEmpty()) {
            index++;
        }
        
        if(index < fullcontent.size()) {
            title = fullcontent.get(index).trim();
            index++; 
        }

        // Extraction de l'introduction (jusqu'à la première ligne contenant un nombre)
        StringBuilder introBuilder = new StringBuilder();
        while(index < fullcontent.size()) {
            String line = fullcontent.get(index).trim();
            
            if(StringUtils.isNumber(line)) {
                break;
            }
            introBuilder.append(line).append("\n");
            index++;
        }
        introduction = introBuilder.toString().trim();
        
        // Extraction des paragraphes
        BookGraph bookGraph = new BookGraph();
        Integer currentId = null;
        Type currentType = Type.NO_TYPE;
        StringBuilder content = new StringBuilder();
        
        for (int i=index; i<fullcontent.size(); i++){
            String line = fullcontent.get(i);
            if(line.trim().isEmpty()) {
                
                continue;
            }
            if(StringUtils.isNumber(line.trim())) {
                // Si un paragraphe est en cours de traitement, on l'ajoute au graphe.
                if(currentId != null) {  
                    String textParagraph = content.toString().trim();
                    Paragraph paragraph = new Paragraph(currentId, textParagraph, currentType);
                    
                    bookGraph.addParagraph(currentId,paragraph);
                    bookGraph.addNode(paragraph);
                    
                    //Mise à jour du comptage du type
                    typeCount.put(currentType, typeCount.getOrDefault(currentType, 0) + 1);
                    
                    content = new StringBuilder();
                    
                }
                
                currentId = Integer.parseInt(line.trim());

                // La ligne qui suit l'id est supposé être le type
                if(i + 1 < fullcontent.size()) {
                    String type = fullcontent.get(i+1).trim();
                    try {
                        currentType = Type.valueOf(type.toUpperCase()); 
                        i++; // Passer la ligne de type
                    } catch (IllegalArgumentException e) {
                        currentType = Type.NO_TYPE;
                    }
                    
                }
                
            } else {
                // Accumulation du texte pour le paragraphe en cours
                content.append(line).append("\n");
            }
        }
        
        // Enregistrement du dernier paragraphe s'il existe.
        if(currentId != null && content.length() > 0) {
            String textParagraph = content.toString().trim();
            Paragraph paragraph = new Paragraph(currentId, textParagraph, currentType);
            bookGraph.addParagraph(currentId,paragraph);
            bookGraph.addNode(paragraph);

            typeCount.put(currentType, typeCount.getOrDefault(currentType, 0) + 1);
        }

        this.graph = bookGraph;
        createLinkBetweenParagraphe();
        
        // Affichage du nombre d'occurences de chaque type de paragraphe
        System.out.println("Comptage des types de paragraphes:");
        for (Map.Entry<Type, Integer> entry : typeCount.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        } 
    }

    /**
     * Crée des liens entre les paragraphes, en analysant le texte de chaque paragraphe.
     * <p>
     * Pour chaque paragraphe, si le texte contient une référence au format "rendez-vous au <id>" (insensible à la casse).
     * Si une correspondance est trouvée, elle extrait l'identifiant, récupère le paragraphe de destination,
     * et crée un lien entre le paragraphe courant et le paragraphe de destination.
     * </p> 
     */
    public void createLinkBetweenParagraphe() {
        Pattern pattern = Pattern.compile("rendez-vous\\s+au\\s+(\\d+)", Pattern.CASE_INSENSITIVE);
        for(Paragraph currentParagraph : this.graph.getNodes()) {
            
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

    /**
     * Cette méthode permet de naviguer dans le livre de manière intéractive
     * <p>
     * La méthode affiche le texte du paragraphe courant, son type et les choix disponibles.
     * L'utilisateur choisi l'identifiant du paragraphe voulu pour continuer la naviguation.
     * Si l'utilisateur entre -1, la naviguation s'arrête.
     * </p>
     * 
     * @param scanner Scanner utilisé pour lire les entrées de l'utilisateur.
     */
    public void browseBook(Scanner scanner) {
        Paragraph currentParagraph = this.graph.getRootNode();
        while(currentParagraph != null) {
            System.out.println("\n--- Paragraphe "+currentParagraph.getId()+" ("+currentParagraph.getType()+")"+" ---");
            System.out.println(currentParagraph.getText());

            Set<Paragraph> choices = getChoicesOf(currentParagraph);
            
            if(choices.isEmpty()) {
                System.out.println("Fin de l'histoire");
                break;
            }
            
            System.out.println("\n Choix disponibles: ");
            for(Paragraph choice : choices) {
                System.out.println("ID: "+choice.getId()+" -type: "+choice.getType());
            }
            // Demande à l'utilisateur de choisir un paragraphe.
            Paragraph nextParagraph = getParagraphValid(scanner, choices);
            
            if(nextParagraph == null) {
                break;
            }
            currentParagraph = nextParagraph; 
        }
    }

    /**
     * Cette méthode valide et retourne le paragraphe choisi par l'utilisateur.
     * <p>
     * L'utilisateur saisit l'identifiant du paragraphe qu'il souhaite explorer.
     * Si cet identifiant est invalide ou ne correspond pas à un des choix disponibles,
     * la méthode redemande à l'utilisateur de saisir un nouvel identifiant valide.
     * Si l'utilisateur entre -1, la méthode retourne null pour indiquer que l'utilisateur a quitté la navigation.
     * </p>
     *
     * @param scanner Scanner utilisé pour lire les entrées de l'utilisateur.
     * @param choices Ensemble des paragraphes disponibles comme choix.
     * @return Le paragraphe choisi ou null si l'utilisateur quitte la navigation.
     */
    public Paragraph getParagraphValid(Scanner scanner, Set<Paragraph> choices) {
        int idChoice = -2;
        Paragraph nexParagraph = null;

        while (true) {
            System.out.println("Entrer l'ID du paragraphe choisi (ou -1 pour quitter): ");
            try {
                idChoice = scanner.nextInt();
                scanner.nextLine();

                if(idChoice == -1) {
                    System.out.println("L'utilisateur a quitté la naviguation");
                    return null;
                }

                nexParagraph = this.graph.getParagraph(idChoice);
                if(nexParagraph != null && choices.contains(nexParagraph)) {
                    return nexParagraph;
                } else {
                    System.out.println("ID invalide! Veuillez saisir un autre identifiant");
                }
            } catch (InputMismatchException e) {
                System.out.println("Saisissez un entier");
                scanner.nextLine();
            }
        }
    }
}