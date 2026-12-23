package exercise_8.Q_3_OrderProcessor;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Sendemail implements Sendmail {
    Pattern p = Pattern.compile("^[0-9A-Za-z.%+-]+@gmail\\.com$");
    public void SendMail(String email){
        Matcher m = p.matcher(email);
        if(m.matches()) {
            System.out.println("Sending confirmation email to " + email);
        }
        else{
            throw new IllegalArgumentException("the email is not of the correct format");
        }
    }
}
