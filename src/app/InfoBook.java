package app;

import java.util.*;
import java.util.stream.Stream;

import utils.*;
import book.*;
import algorithm.*;

public class InfoBook {
    public static void main(String[] args) {
        String filepath = "resources/le_voleur_d_ames.txt";
        FileResult fileResult = new FileResult() {
            @Override
            public void onSuccess(Stream<String> lines) {
                TextBookIt tb = new TextBookIt(lines);
                getCountType(tb);
                System.out.println("\n");
                shortestPath(tb);
                System.out.println("\n");
                longuestPath(tb);
                System.out.println("\n");
                askForParagraph(tb);
                System.out.println("\n");
                List<Paragraph> shortPathToDie = findShortestPathToType(tb, tb.getParagraph(1), Type.MORT);
                for(Paragraph p : shortPathToDie) {
                    System.out.println(p.getId());
                }
                /*if(!tb.isEndingParagraph(tb.getParagraph(21))) {
                    System.out.println(tb.getParagraph(21).getType());
                    //System.out.println("Le paragraphe n'est pas une fin");
                    System.out.println("Le paragraphe est une fin");
                } else {
                    System.out.println(tb.getParagraph(21).getType());
                    System.out.println("erreur, ça devrait être une fin");
                    //System.out.println("erreur, ça ne devrait pas être une fin");
                }*/
                //System.out.println(tb.findType("defaite"));
            }

            @Override
            public void onFail(Exception e) {
                System.out.println("Erreur: "+e.getMessage());
            }
        };
        FileUtils.open(filepath, fileResult);
    }

    /**
     * Cette méthode parcourt tous les paragraphes du livre, récupère le type de chacun. 
     * Et pour chaque type extrait, on utilise la méthode {@link getOrDefault} qui retourne la valeur
     * associé au type extrait s'il elle existe dans la map et 0 sinon. Ensuite, elle incrémente de 1 la valeur obtenue
     * et met à jour la map avec le type et la nouvelle valeur.
     * 
     * Et enfin, on affiche la clé (type de paragraphe) et sa valeur (nombre de fois qu'il a été vu).
     * 
     * @param book  livre qu'on va parcourir pour avoir chaque type  
     */
    private static void getCountType(TextBookIt book) {
        Map<Type, Integer> countType = new HashMap<>();
        for(Paragraph paragraph : book.getGraph().getAllNodes()) {
            Type typeParagraph = paragraph.getType();
            countType.put(typeParagraph, countType.getOrDefault(typeParagraph, 0) + 1);
        }
        System.out.println("Nombres d'occurences des types: ");
        for(Map.Entry<Type, Integer> entry : countType.entrySet()) {
            System.out.println(entry.getKey()+": "+entry.getValue());
        }
    }

    /**
     * Cette méthode renvoie le plus court chemin entre un paragraphe de départ et un paragraphe d'arrivée au sein du graph.
     * Elle utilise la classe {@link Bfs} qui contient la méthode {@link bfs} pour chercher le plus court chemin.
     * 
     * @param book  graph (livre) où on va chercher le plus court chemin entre les paragraphes.
     */
    private static void shortestPath(TextBookIt book) {
        BookGraph graph = book.getGraph();
        try {
            List<Paragraph> shortPath = BFS.bfs(graph, book.getParagraph(167), book.getParagraph(257));
            System.out.println("Chemin le plus court: ");
            for(Paragraph p : shortPath) {
                System.out.println(p.getId());
            }    
        } catch (NullPointerException e) {
            System.out.println("Accès impossible pour l'identifiant: "+e.getMessage());
        }   
    }

    /**
     * Cette méthode affiche le plus long chemin entre un paragraphe de départ et un paragraphe d'arrivée au sein du graph.
     * Elle utilise la classe {@link LonguestPathDfs} qui contient la méthode {@link foundLonguestPath} pour chercher le plus long chemin.
     * 
     * @param book  graph (livre) où on va chercher le plus long chemin entre les paragraphes.
     */
    private static void longuestPath(TextBookIt book) {
        BookGraph graph = book.getGraph();
        try {
            List<Paragraph> longPath = DFS.dfs(graph, book.getParagraph(167), book.getParagraph(257));
            System.out.println("Chemin le plus long");
            for(Paragraph p : longPath) {
                System.out.println(p.getId());
            }    
        } catch (NullPointerException e) {
            System.out.println("Accès impossible de l'identifiant: "+e.getMessage());
        }
        
    }

    /**
     * Cette méthode est générale, on lui demande tout ce qu'on veut savoir au niveau des paragraphes du graph,et elle nous les affiche.
     * On affiche les types de chaque paragraphes ou bien d'un paragraphe spécifique. Également, on affiche les voisins d'un paragraphe ou bien de tous les paragraphes.
     * 
     * @param book graph contenant le paragraph
     */
    private static void askForParagraph(TextBookIt book) {
        BookGraph graph = book.getGraph();
        try {
            int targetParagraphId = graph.getParagraph(1).getId(); //Définir l'identifiant cible.
            Type targetParagraphType = graph.getParagraph(1).getType(); //définir le type cible d'un identifiant donné.
            Set<Paragraph> neighbor = graph.getChildren(graph.getParagraph(1)); //définir l'identifiant poir connaître ses voisins.
            List<Integer> neighborId = new ArrayList<>(); //Utiliser pour avoir seulement les id des voisins.
            for(Paragraph p : neighbor) {
                neighborId.add(p.getId());
            }
            System.out.println("Type du paragraphe "+targetParagraphId+" -> "+targetParagraphType);
            System.out.println("Les voisins du paragraphe "+targetParagraphId+" sont "+neighborId);    
        } catch (NullPointerException e) {
            System.out.println("Accès impossible de l'identifiant: "+e.getMessage());
        }
    }

    private static List<Paragraph> findShortestPathToType(TextBookIt book, Paragraph start, Type targetType) {
        BookGraph graph = book.getGraph();
        List<Paragraph> shortestPath = null;
    
        for (Paragraph paragraph : graph.getAllNodes()) {
            if (paragraph.getType() == targetType) {
                List<Paragraph> path = BFS.bfs(graph, start, paragraph);
                if (!path.isEmpty()) {
                    if (shortestPath == null || path.size() < shortestPath.size()) {
                        shortestPath = path;
                    }
                }
            }
        }
        return (shortestPath != null) ? shortestPath : new ArrayList<>();
    }   
}
