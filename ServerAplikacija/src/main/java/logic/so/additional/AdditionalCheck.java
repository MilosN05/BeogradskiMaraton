package logic.so.additional;

import java.io.BufferedReader;
import java.io.PrintWriter;
import java.time.LocalDate;

public class AdditionalCheck {
    public static boolean checkJMBG(String JMBG) {
        if (JMBG == null || JMBG.length()!=13)
            return false;

        for (int i =0;i<JMBG.length();i++) {
            if (!Character.isDigit(JMBG.charAt(i)))
                return false;
        }

        String dan = JMBG.substring(0,2);
        String mesec = JMBG.substring(2,4);
        String yyy = JMBG.substring(4,7);

        String y= "";
        char prvoY=JMBG.charAt(4);
        if (prvoY==9)
            y="1";
        else
            y="2";

        String yyyy = y+yyy;

        try {
            LocalDate.of(Integer.parseInt(yyyy),Integer.parseInt(mesec),Integer.parseInt(dan));
        } catch (Exception e) {
            return false;
        }

        return true;
    }

    public static boolean checkEmail(String email) {

        if (email==null || email.isEmpty())
            return false;

        email = email.trim();

        return email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
    }


    public static String readLineInput(String string) {
        if (string==null || string.isEmpty())
            return null;
        return string;
    }


    public static void main(String[] args ) {
        String stagod = "2407005";
        System.out.println(stagod.substring(4,7));

        System.out.println(Integer.parseInt("03"));
    }
}
