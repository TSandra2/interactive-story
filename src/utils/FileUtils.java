package utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.stream.Stream;

/**
 * Classe utilitaire pour lire des fichiers texte.
 *
 * <p>Cette classe propose une méthode statique <code>open</code> qui lit un fichier ligne par ligne
 * et transmet le flux de lignes à un gestionnaire {@link FileResult}.</p>
 *
 * <p>En cas de succès, la méthode <code>onSuccess</code> du gestionnaire est appelée avec le flux des lignes.
 * En cas d'erreur, la méthode <code>onFail</code> est appelée avec l'exception levée.</p>
 *
 * <p>Cette classe ne gère pas le contenu directement mais délègue le traitement via l'interface <code>FileResult</code>.</p>
 */
public class FileUtils {

    /**
     * Ouvre un fichier en lecture et transmet les lignes à un gestionnaire personnalisé.
     *
     * <p>La méthode lit le fichier situé au chemin <code>path</code> à l'aide d'un {@link BufferedReader},
     * puis transmet le flux de lignes à l'objet <code>fileResult</code>. Les exceptions sont capturées et
     * transmises à <code>fileResult.onFail</code>.</p>
     *
     * @param path Le chemin du fichier à lire.
     * @param fileResult Le gestionnaire à utiliser pour traiter le flux de lignes ou les erreurs.
     */
    public static void open(String path, FileResult fileResult){
        try(BufferedReader reader = new BufferedReader(new java.io.FileReader(path))) {
            try(Stream<String> lines = reader.lines()){
                fileResult.onSuccess(lines);
            }
        } catch (IOException e) {
            fileResult.onFail(e);
        }
    }

}
