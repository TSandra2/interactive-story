package app;

import java.util.*;
import java.util.stream.Stream;

import utils.*;
import book.*;

public class MainSoulThief {
    public static void main(String[] args) {
        String filepath = "resources/le_voleur_d_ames.txt";
        Scanner scanner = new Scanner(System.in);

        FileResult fileResult = new FileResult() {
            @Override
            public void onSuccess(Stream<String> lines) {
                TextBook book = new TextBook(lines);

                System.out.println("======"+book.getTitle()+"======");
                System.out.println(book.getParagraphById(0));

                browseBook(scanner, book);
            }

            @Override
            public void onFail(Exception e) {
                System.out.println("Erreur, Le fichier est introuvable "+e.getMessage());
            }
        };
        FileUtils.open(filepath, fileResult);
        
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
    public static void browseBook(Scanner scanner, TextBook book) {
        Paragraph currentParagraph = book.getGraph().getRootNode();
        
        while(!book.isEndingParagraph(currentParagraph)) {
            System.out.println("\n--- Paragraphe "+currentParagraph.getId()+" ("+currentParagraph.getType()+")"+" ---");
            System.out.println(currentParagraph.getText());

            Set<Paragraph> choices = book.getChoicesOf(currentParagraph);
            

            if(choices.isEmpty()) {
                System.out.println("Fin de l'histoire");
                break;
            }
            
            System.out.println("\n Choix disponibles: ");
            for(Paragraph choice : choices) {
                System.out.println("ID: "+choice.getId()+" -type: "+choice.getType());
            }
            // Demande à l'utilisateur de choisir un paragraphe.
            Paragraph nextParagraph = getParagraphValid(scanner, choices, book);
            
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
    private static Paragraph getParagraphValid(Scanner scanner, Set<Paragraph> choices, TextBook book) {
        int idChoice = -2;
        Paragraph nextParagraph = null;

        while (true) {
            System.out.println("Entrer l'ID du paragraphe choisi (ou -1 pour quitter): ");
            try {
                idChoice = scanner.nextInt();
                scanner.nextLine();

                if(idChoice == -1) {
                    System.out.println("L'utilisateur a quitté la naviguation");
                    return null;
                }

                nextParagraph = book.getParagraphById(idChoice);
                if(nextParagraph != null && choices.contains(nextParagraph)) {
                    return nextParagraph;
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
        

