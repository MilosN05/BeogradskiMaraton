package logic.so.mm;

import logic.so.additional.AdditionalCheck;

import java.io.BufferedReader;
import java.io.PrintWriter;

public class OutM {

    public static int userMenu(PrintWriter out, BufferedReader in, String username) throws Exception{
        if (out==null || in==null)
            throw new Exception("Ne postoji tok za slanje ili primanje podataka!");


        if (username.equals("GOST"))
            out.println("\t\t\t\t\t\t\tGLAVNI MENI (GOST)\n\t1: Slobodna mesta | 2: Brza prijava | 3: Dosadašnje prjiave | 4: Registracija  | 5: Login | 0: Izlaz");
        else
            out.println("\t\t\t\t\t\t\tGLAVNI MENI ("+username+")\n\t1: Slobodna mesta | 2: Prijava | 3: Dosadašnje prjiave | 4. Izmeni prijavu | 5. Otkaži prijavu | 6: Odloguj se | 0: Izlaz");
        out.println("Unesi odgovor:");
        String odgovorKorisnik = AdditionalCheck.readLineInput(in.readLine()).trim();
        int odgovorKorisnikInt;

        try {
            odgovorKorisnikInt = Integer.parseInt(odgovorKorisnik);
        } catch (NumberFormatException e) {
            out.println("Odgovor mora biti jedan od ponuđenih brojeva !");
            odgovorKorisnikInt = 0;
        }

        return odgovorKorisnikInt;
    }
}
