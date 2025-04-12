package book;

public class StringUtils {
    private StringUtils(){}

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
}
