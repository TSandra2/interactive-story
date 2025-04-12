package book;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Stream;

public class MainVoleurDames {
    public static void main(String[] args) {
        String filepath = "book/books/le-voleur-des-dames.txt";
        try (Stream<String> lines = Files.lines(Paths.get(filepath))){
            Scanner scanner = new Scanner(System.in);
            TextBook tb = new TextBook(lines, "", "");

            System.out.println("======"+tb.getTitle()+"======");
            System.out.println("\n"+tb.getIntroduction());
            System.out.println("\nAppuyer sur entrée pour commencer votre aventure.");
            scanner.nextLine();

            tb.browseBook(scanner);
            //System.out.println(tb.getTitle());
            //System.out.println(tb.getIntroduction());
            //System.out.println(tb.getParagraphe(1));
            //System.out.println(tb.getGraph().getRootNode());
            
        } catch (IOException e) {
            System.out.println("Erreur lors de l'ouverture du fichier: "+e.getMessage());
        }
        
    }

    
}
        

