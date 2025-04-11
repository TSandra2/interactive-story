package utils;

/**
 * La classe StringUtils fournit des méthodes utilitaires pour manipuler des chaînes de caractères.
 * <p>Note : Cette classe ne doit pas être instanciée, car son constructeur est privé.</p>
 */
public class StringUtils {

    /**
     * Constructeur privé pour éviter l'instanciation de cette classe utilitaire.
     */
    private StringUtils(){}

    /**
     * Vérifie si la chaîne donnée peut être interprétée comme un nombre.
     *
     * <p>La méthode essaie de convertir la chaîne en un nombre en utilisant {@link Double#parseDouble(String)}.
     * Si la conversion réussit, la méthode retourne <code>true</code>. Sinon, elle retourne <code>false</code>.</p>
     *
     * @param value La chaîne à vérifier.
     * @return <code>true</code> si la chaîne peut être convertie en un nombre valide, <code>false</code> sinon.
     * @throws NullPointerException Si la valeur est <code>null</code>.
     */
    public static boolean isNumber(String value){
        if(value == null || value.isEmpty()){
            return false;
        }
        try{
            Double.parseDouble(value);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Vérifie si une chaîne est nulle ou vide.
     *
     * @param value La chaîne à vérifier.
     * @return <code>true</code> si la chaîne est nulle ou vide, <code>false</code> sinon.
     */
    public static boolean isNullOrEmpty(String value) {
        return value == null || value.isEmpty();
    }
}
