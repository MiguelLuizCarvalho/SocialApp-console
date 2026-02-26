package SocialApp.util;
import java.util.regex.Pattern;

public class EmailValidator {
    public static boolean emailValido(String email) {
        String regex = "^[A-Za-z0-9+_.-]+@gmail.com$";
        return Pattern.matches(regex, email);

    }
}