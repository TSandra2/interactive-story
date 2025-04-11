package utils;

import java.util.stream.Stream;

/**
 * Interface pour gérer le résultat de la lecture d'un fichier.
 */
public interface FileResult {
    /**
     * Appelée lorsque la lecture du fichier réussit.
     *
     * @param lines Le flux de lignes lues depuis le fichier.
     */
    void onSuccess(Stream<String> lines);

    /**
     * Appelée lorsqu'une erreur survient lors de la lecture du fichier.
     *
     * @param exception L'exception levée.
     */
    void onFail(Exception error);
}
