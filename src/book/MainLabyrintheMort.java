package book;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.stream.Stream;

public class MainLabyrintheMort {
    public static void main(String[] args) {
        String filepath = "book/books/le-labyrinthe-de-la-mort.txt";
        try (Stream<String> lines = Files.lines(Paths.get(filepath))){
            Scanner scanner = new Scanner(System.in);
            TextBook tb = new TextBook(lines, "", "");
            tb.browseBook(scanner);
            //System.out.println();
            //System.out.println(tb.getGraph().getRootNode());
            
        } catch (IOException e) {
            System.out.println("Erreur lors de l'ouverture du fichier: "+e.getMessage());
        }
    }
}
