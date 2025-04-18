package app;

import java.util.*;
import java.util.stream.Stream;

import utils.*;
import book.*;

/**
 * Point d’entrée de l’application “InfoBook”.
 * <p>Charge un livre depuis un fichier, construit son graphe
 * de paragraphes, lance plusieurs analyses (degrés, plus courts
 * chemins, densité, connexité, etc.) et affiche les résultats
 * dans la console.</p>
 */
public class InfoBook {
    public static void main(String[] args) {
        String filepath = "resources/le_voleur_d_ames.txt";
        FileResult fileResult = new FileResult() {
            @Override
            public void onSuccess(Stream<String> lines) {
                TextBook tb = new TextBook(lines);
                ParagraphAnalyzer analyzer = new ParagraphAnalyzer(tb.getGraph());
                System.out.println("------ Analyse des types de paragraphes ------");
                System.out.println("Nombres d'occurences des types: ");
                Map<Type, Integer> countType = analyzer.getCountType();
                for(Map.Entry<Type, Integer> entry : countType.entrySet()) {
                    System.out.println(entry.getKey()+": "+entry.getValue());
                }

                System.out.println("\n------ Chemin le plus court ------");
                try {
                    Paragraph start = tb.getParagraphById(167);
                    Paragraph end = tb.getParagraphById(257);
                    List<Paragraph> shortPath = analyzer.shortestPath(start, end);
                    System.out.println("Chemin le plus court: ");
                    for(Paragraph p : shortPath) {
                        System.out.println(p.getId());
                    }    
                } catch (NullPointerException e) {
                    System.out.println("Accès impossible pour l'identifiant: "+e.getMessage());
                }   

                System.out.println("\n------ Chemin le plus long ------");
                try {
                    Paragraph start = tb.getParagraphById(167);
                    Paragraph end = tb.getParagraphById(257);
                    List<Paragraph> longPath = analyzer.longuestPath(start, end);
                    System.out.println("Chemin le plus long");
                    for(Paragraph p : longPath) {
                        System.out.println(p.getId());
                    }    
                } catch (NullPointerException e) {
                    System.out.println("Accès impossible de l'identifiant: "+e.getMessage());
                }

                System.out.println("\n------ Plus court chemin vers un type VICTOIRE depuis 167 ------");
                Paragraph start = tb.getParagraphById(167);
                List<Paragraph> pathToVictory = analyzer.findShortestPathToType(start, Type.VICTOIRE);
                for(Paragraph p : pathToVictory) {
                    System.out.println(p.getId());
                }

                System.out.println("\n------ Nombre de chemins vers un type DEFAITE depuis 167 ------");
                int nbPaths = analyzer.countPathsToType(start, Type.MORT);
                System.out.println("Nombre de chemins différents : " + nbPaths);

                System.out.println("\n------- Informations sur le graphe ------------------");
                try (Scanner scanner = new Scanner(System.in)) {
                    System.out.print("Entrez l'ID du paragraphe pour lequel vous voulez les degrés : ");
                    int id = scanner.nextInt();
                    Paragraph p = tb.getParagraphById(id);

                    if(p == null) {
                        System.out.println("Paragraphe introuvable à l'id "+id);
                    } else {
                        System.out.printf("Paragraphe %d → degré sortant = %d, degré entrant = %d, degré total = %d%n", id, analyzer.getOutDegrees(p), analyzer.getInDegrees(p), analyzer.getTotalDegrees(p));
                    }
                }
                System.out.printf("Degré moyen du graphe : %.2f%n", analyzer.getAverageDegrees());
                System.out.printf("Densité du graphe : %.4f%n", analyzer.getDensity());
                System.out.printf("Connexité faible ? : %b%n", analyzer.isWeaklyConnected());
            }

            @Override
            public void onFail(Exception e) {
                System.out.println("Erreur: "+e.getMessage());
            }
        };
        FileUtils.open(filepath, fileResult);
    }
}
