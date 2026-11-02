import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MatchPhoneNumber {
    public static void main(String[] args){
        String regexp = args[0];

        Pattern pattern = Pattern.compile("\\([0-9]{3}\\)[0-9]{3}-[0-9]{4}|[0-9]{3}-[0-9]{4}");
        Matcher matcher = pattern.matcher(regexp);
        if (matcher.matches()){
            System.out.print("matches");
        } else {
            System.out.print("no matches");
        }
    }
}
