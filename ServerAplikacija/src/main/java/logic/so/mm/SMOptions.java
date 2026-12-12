package logic.so.mm;

import domain.*;
import logic.Controller;
import logic.so.additional.AdditionalCheck;

import java.io.BufferedReader;
import java.io.PrintWriter;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

public class SMOptions {

    public static void prikaziSlobodnaMesta(PrintWriter out, Controller controller) throws Exception{

        if (out==null || controller==null   )
            throw new Exception("Ne postoji tok za slanje ili instanca za rad sa bazom !");
        try {
            List<Trka> trke = controller.getAllTrka();
            for (Trka trka : trke) {
                out.println(trka);

            }

        } catch (Exception e) {
            throw new Exception(e);
        }
    }


    public static boolean prijaviOsobuNaTrku(Ucesnik ucesnik, PrintWriter out, BufferedReader in, Controller controller) throws Exception{


        ///@apiNote
        ///Napomena metoda vraća false ako nije došlo do prevremenog završetka od strane korisnika, u protivnom vraća true

        if (out==null || in==null || controller==null)
            throw new Exception("Ne postoji tok za slanje ili primanje podataka ili instanca za rad sa bazom!");

        String ime,prezime,JMBG,email;
        if (ucesnik==null) {
            out.println("Unesi ime:");
            ime = AdditionalCheck.readLineInput(in.readLine()).trim();

            out.println("Unesi prezime:");
            prezime = AdditionalCheck.readLineInput(in.readLine()).trim();

            out.println("Unesi JMBG:");
            JMBG = AdditionalCheck.readLineInput(in.readLine()).trim();


            while (!AdditionalCheck.checkJMBG(JMBG)) {
                out.println("JMBG mora da sadrži 13 karaktera, prva dva su dani, druga dva mesec, naredna tri godina rođenja osobe !");
                out.println("Unesi ponovo (JMBG) | 0: Izlaz :");
                JMBG = AdditionalCheck.readLineInput(in.readLine()).trim();
                if (JMBG.equals("0")) {
                    return true;
                }
            }


            out.println("Unesi email:");
            email = AdditionalCheck.readLineInput(in.readLine()).trim();


            while (!AdditionalCheck.checkEmail(email)) {
                out.println("Neodgovarajuća forma email-a !");
                out.println("Unesi ponovo (email) | 0: Izlaz :");
                email = AdditionalCheck.readLineInput(in.readLine()).trim();
                if (email.equals("0"))
                    return true;
            }




        }
        else {
            ime=ucesnik.getIme();
            prezime=ucesnik.getPrezime();
            email=ucesnik.getEmail();
            JMBG=ucesnik.getJMBG();
        }

        out.println("Unesi trku (1 - Maraton | 2 - Trka na 10 km | 3 - Polumaraton):");
        String idTrke = AdditionalCheck.readLineInput(in.readLine()).trim();

        while (!idTrke.equals("1") && !idTrke.equals("2") && !idTrke.equals("3")) {
            out.println("ID maratona neodgovarajući !");
            out.println("Unesi ponovo (ID) | 0: Izlaz :");
            idTrke = AdditionalCheck.readLineInput(in.readLine()).trim();
            ;
            if (idTrke.equals("0"))
                return true;
        }

        out.println("Unesi veličinu majice (S, M, L, XL):");

        String vmString = AdditionalCheck.readLineInput(in.readLine()).trim();
        ;
        while (!vmString.equals("S") && !vmString.equals("M") && !vmString.equals("L") && !vmString.equals("XL")) {
            out.println("Nepostojeća veličina majice !");
            out.println("Unesi ponovo (veličina) | 0: Izlaz :");
            vmString = AdditionalCheck.readLineInput(in.readLine()).trim();
            ;
            if (vmString.equals("0"))
                return true;
        }

        VelicinaMajice vm = VelicinaMajice.valueOf(vmString);

        ///Kreiraj getByIdUcesnik i proveri ime prezime i JMBG da li se slazu i da li postoji takav korisnik u bazi
        try {
            Ucesnik ucesnikPoJMBG = controller.getUcesnikByJMBG(JMBG);

            if (!ucesnikPoJMBG.getIme().equals(ime) || !ucesnikPoJMBG.getPrezime().equals(prezime)) {
                out.println("Ime i prezime ne odgovaraju unetom JMBG-u, prekidamo izršavanje prijave !\n");
                return true;
            }


            ///Opciono pribavi objekat trke sa datim id trke
            Trka trka;

            trka = controller.getTrkaById(Long.parseLong(idTrke));


            LocalDateTime datumVremeStarta = trka.getDatumVremeStarta();
            LocalDateTime sada = LocalDateTime.now();

            long preostaloSati = Duration.between(sada, datumVremeStarta).toHours();
            if (preostaloSati <= 48) {
                out.println("Ostalo je manje od 48 sati do starta trke, stoga, nije više moguće prijavite se za istu !\n");
                return true;
            }


            StartniPaket startniPaket=StartniPaket.OBICAN;
            if (ucesnik!=null) {
                out.println("Unesite da li želite VIP startni paket ?, (da/ne):");
                String uzmiVip = AdditionalCheck.readLineInput(in.readLine()).trim();

                while (!uzmiVip.equalsIgnoreCase("da") && !uzmiVip.equalsIgnoreCase("ne")) {
                    out.println("Neodgovarajuć odgovor !");
                    out.println("Unesi ponovo (da/ne) | 0: Izlaz :");
                    uzmiVip = AdditionalCheck.readLineInput(in.readLine()).trim();

                    if (uzmiVip.equals("0"))
                        return true;
                }

                if (uzmiVip.equalsIgnoreCase("da"))
                    startniPaket=StartniPaket.VIP;

            }


            /// Na kraju pozovi operaciju za kreiranje unosa prijave

            boolean dodanaPrijava = controller.addPrijavaUcesnik(ucesnikPoJMBG, trka, vm,startniPaket);

            if (!dodanaPrijava) {
                out.println("Neuspeh u dodavanju prijave, molimo Vas ponovite ponovo kasnije !\n");
                return true;
            }

            ///Na kraju posalji txt file ili stagod to cemo da smislimo korisniku da je uspesno kreirana prijava


            PrijavaUcesnik prijavaUcesnik = controller.getPrijavaByUcesnikAndTrka(ucesnikPoJMBG, trka);
            out.println("Prijava je uspešna. Potvrda je sačuvana.");
            out.println("POČETAK FAJLA: potvrda_" + ucesnikPoJMBG.getJMBG() + "_" + prijavaUcesnik.getStartniBroj() + ".txt");
            out.println("=== POTVRDA O PRIJAVI ZA TRKU ===");
            out.println("Startni broj: " + prijavaUcesnik.getStartniBroj());
            out.println("Ime i prezime: " + ime + " " + prezime);
            out.println("JMBG: " + ucesnikPoJMBG.getJMBG());
            out.println("E-mail: " + ucesnikPoJMBG.getEmail());
            out.println("Trka: " + trka.getNaziv());
            out.println("Datum i vreme starta: " + trka.getDatumVremeStarta());
            out.println("Veličina majice: " + prijavaUcesnik.getVelicinaMajice());
            out.println("Startni paket: " + prijavaUcesnik.getStartniPaket());
            out.println("Datum prijave: " + prijavaUcesnik.getDatumPrijave());
            out.println("Plaćanje startnine: " + (prijavaUcesnik.isPlacaStartninu() ? "DA" : "NE"));
            out.println("KRAJ FAJLA");



        } catch (Exception e) {
            out.println(e.getMessage() + "\n");
        }

        return false;


    }

    public static boolean dosadasnjePrijave(Ucesnik ucesnik, PrintWriter out, BufferedReader in, Controller controller) throws Exception{


        ///@apiNote
        ///Napomena metoda vraća false ako nije došlo do prevremenog završetka od strane korisnika, u protivnom vraća true
        ///Ovde se pod prevremenim zavšetkom podrazumeva i ako korisnik unese pogrešan Email ili JMBG.

        if (out==null || in==null || controller==null)
            throw new Exception("Ne postoji tok za slanje ili primanje podataka ili instanca za rad sa bazom!");



        String JMBG,email;


        if (ucesnik==null) {
            out.println("Unesi JMBG:");
            JMBG = AdditionalCheck.readLineInput(in.readLine()).trim();


            while (!AdditionalCheck.checkJMBG(JMBG)) {
                out.println("JMBG mora da sadrži 13 karaktera, prva dva su dani, druga dva mesec, naredna tri godina rođenja osobe !");
                out.println("Unesi ponovo (JMBG) | 0: Izlaz :");
                JMBG = AdditionalCheck.readLineInput(in.readLine()).trim();
                if (JMBG.equals("0")) {
                    return true;
                }
            }


            out.println("Unesi email:");
            email = AdditionalCheck.readLineInput(in.readLine()).trim();


            while (!AdditionalCheck.checkEmail(email)) {
                out.println("Neodgovarajuća forma email-a !");
                out.println("Unesi ponovo (email) | 0: Izlaz :");
                email = AdditionalCheck.readLineInput(in.readLine()).trim();
                if (email.equals("0"))
                    return true;
            }


            Ucesnik ucesnikPoJMBG = controller.getUcesnikByJMBG(JMBG);
            if (!ucesnikPoJMBG.getEmail().equals(email)) {
                out.println("Email-u korisnika ne odgovara JMBG, pokušajte ponovo !\n");
                return true;
            }
        }
        else {
            JMBG=ucesnik.getJMBG();
            email=ucesnik.getEmail();
        }
        try {
            List<PrijavaUcesnik> prijaveUcesnika = controller.getPrijaveByJMBG(JMBG);

            if (prijaveUcesnika.isEmpty())
                out.println("Nemate do sada ni jednu prijavu !\n");
            else
                for (int i = 0; i < prijaveUcesnika.size(); i++) {
                    LocalDateTime datumVremeStarta = prijaveUcesnika.get(i).getIdTrka().getDatumVremeStarta();
                    LocalDateTime sada = LocalDateTime.now();

                    long preostaloSati = Duration.between(sada, datumVremeStarta).toHours();

                    StatusPrijave status;
                    if (preostaloSati < 48)
                        status = StatusPrijave.ZAKLJUCANA;
                    else if (sada.isAfter(datumVremeStarta))
                        status = StatusPrijave.ZAVRSENA;
                    else
                        status = StatusPrijave.U_OBRADI;

                    out.println(("\t " + (i + 1) + ". " +  "Naziv: " + prijaveUcesnika.get(i).getIdTrka().getNaziv()));
                    out.println("\t " + "Datum i vreme starta:" + datumVremeStarta);
                    out.println("\t " + "Veličina majice: " + prijaveUcesnika.get(i).getVelicinaMajice());
                    out.println("\t " + "Status prijave:" + status);
            }

        } catch (Exception e) {
            out.println(e.getMessage() + "\n");
        }

        return false;

    }


    public static boolean registracijaKorisnika(PrintWriter out, BufferedReader in, Controller controller) throws Exception {


        ///@apiNote
        ///Napomena metoda vraća false ako nije došlo do prevremenog završetka od strane korisnika, u protivnom vraća true

        if (out==null || in==null || controller==null)
            throw new Exception("Ne postoji tok za slanje ili primanje podataka ili instanca za rad sa bazom!");

        out.println("----REGISTRACIJA----\n");


        out.println("Unesi korisničko ime (username):");
        String korisnickoIme = AdditionalCheck.readLineInput(in.readLine()).trim();

        out.println("Unesi šifru (password):");
        String sifra = AdditionalCheck.readLineInput(in.readLine()).trim();

        out.println("Unesi ime:");
        String ime = AdditionalCheck.readLineInput(in.readLine()).trim();

        out.println("Unesi prezime:");
        String prezime = AdditionalCheck.readLineInput(in.readLine()).trim();


        out.println("Unesi JMBG:");
        String JMBG = AdditionalCheck.readLineInput(in.readLine()).trim();


        while (!AdditionalCheck.checkJMBG(JMBG)) {
            out.println("JMBG mora da sadrži 13 karaktera, prva dva su dani, druga dva mesec, naredna tri godina rođenja osobe !");
            out.println("Unesi ponovo (JMBG) | 0: Izlaz :");
            JMBG = AdditionalCheck.readLineInput(in.readLine()).trim();
            if (JMBG.equals("0")) {
                return true;
            }
        }


        out.println("Unesi email:");
        String email = AdditionalCheck.readLineInput(in.readLine()).trim();


        while (!AdditionalCheck.checkEmail(email)) {
            out.println("Neodgovarajuća forma email-a !");
            out.println("Unesi ponovo (email) | 0: Izlaz :");
            email = AdditionalCheck.readLineInput(in.readLine()).trim();
            if (email.equals("0"))
                return true;
        }


        ///sazovi operaciju za registrovanje
        Ucesnik ucesnik = new Ucesnik(sifra,korisnickoIme,JMBG,ime,prezime,email);

        try {
            boolean usKreirano = controller.insertUcesnik(ucesnik);

            if (usKreirano)
                out.println("Uspešno kreiran nalog, možete se ulogovati.\n");
            else
                out.println("Neuspešno kreiranje naloga sa datim podacima.\n");
        } catch (Exception e) {
            out.println(e.getMessage() + "\n");
        }

        return false;

    }


    public static Ucesnik logovanjeKorisnika(PrintWriter out, BufferedReader in, Controller controller)  throws Exception{

        ///@apiNote
        ///Napomena metoda vraća false ako nije došlo do prevremenog završetka od strane korisnika, u protivnom vraća true

        if (out==null || in==null || controller==null)
            throw new Exception("Ne postoji tok za slanje ili primanje podataka ili instanca za rad sa bazom!");


        out.println("----LOGOVANJE----\n");

        out.println("Unesi korisničko ime (username):");
        String korisnickoIme = AdditionalCheck.readLineInput(in.readLine()).trim();

        out.println("Unesi šifru (password):");
        String sifra = AdditionalCheck.readLineInput(in.readLine()).trim();

        //sazovi operaciju za logovanje
        //ako su parametri tacni, ucitaj novi meni, tj meni za korisnike koji su ulogovani


        try {
            Ucesnik ulUcesnik = controller.logInUcesnik(korisnickoIme,sifra);

            if (ulUcesnik!=null) {
                out.println("Uspešno ste se ulogovali !.\n");
                return ulUcesnik;
            }
            else
                out.println("Neuspešno logovanje korisnika sa datim podacima.\n");
        } catch (Exception e) {
            out.println(e.getMessage() + "\n");
        }

        return null;
    }

    public static boolean odjavljivanjeOdTrke(Ucesnik ucesnik, PrintWriter out, BufferedReader in, Controller controller) throws Exception {
        ///@apiNote
        ///Napomena metoda vraća false ako nije došlo do prevremenog završetka od strane korisnika, u protivnom vraća true

        if (out==null || in==null || controller==null)
            throw new Exception("Ne postoji tok za slanje ili primanje podataka ili instanca za rad sa bazom!");


        try {
            List<PrijavaUcesnik> prijaveUcesnika = controller.getPrijaveByJMBG(ucesnik.getJMBG());





                PrijavaUcesnik odabranaPrijava = odabirPrijaveUcesnika(ucesnik, out, in, controller, "od koje želite da se odjavite");
                if (odabranaPrijava==null)
                    return false;


                LocalDateTime datumVremeStarta = odabranaPrijava.getIdTrka().getDatumVremeStarta();
                LocalDateTime sada = LocalDateTime.now();

                long preostaloSati = Duration.between(sada, datumVremeStarta).toHours();

                if (preostaloSati<48) {
                    out.println("Nije moguće otkazati prijavu za datu trku, preostalo je manje od 48 sati do iste ili je završena !\n");
                }
                else {


                    boolean obrisana = controller.deletePrijavaUcesnik(odabranaPrijava);

                    if (obrisana)
                        out.println("Uspešno obrisana odabrana prijava !");
                    else
                        out.println("Neuspeh pri brisanju odabrane prijave !");
                }

        } catch (Exception e) {
            out.println(e.getMessage()+"\n");
        }

        return false;
    }

//
    public static boolean izmenaPrijaveNaTrku(Ucesnik ucesnik,PrintWriter out, BufferedReader in, Controller controller) throws Exception {
        ///@apiNote
        ///Napomena metoda vraća false ako nije došlo do prevremenog završetka od strane korisnika, u protivnom vraća true

        if (out==null || in==null || controller==null)
            throw new Exception("Ne postoji tok za slanje ili primanje podataka ili instanca za rad sa bazom!");


        try {
                PrijavaUcesnik odabranaPrijava = odabirPrijaveUcesnika(ucesnik, out, in, controller, "koju želite da ažurirate");
                if (odabranaPrijava==null)
                    return false;



                LocalDateTime datumVremeStarta = odabranaPrijava.getIdTrka().getDatumVremeStarta();
                LocalDateTime sada = LocalDateTime.now();

                long preostaloSati = Duration.between(sada, datumVremeStarta).toHours();

                if (preostaloSati<48) {
                    out.println("Nije moguće ažurirati prijavu za datu trku, preostalo je manje od 48 sati do iste ili je završena !\n");
                }
                else {


                    out.println("Unesi trku (1 - Maraton | 2 - Trka na 10 km | 3 - Polumaraton):");
                    String idTrke = AdditionalCheck.readLineInput(in.readLine()).trim();

                    while (!idTrke.equals("1") && !idTrke.equals("2") && !idTrke.equals("3")) {
                        out.println("ID maratona neodgovarajući !");
                        out.println("Unesi ponovo (ID) | 0: Izlaz :");
                        idTrke = AdditionalCheck.readLineInput(in.readLine()).trim();
                        ;
                        if (idTrke.equals("0"))
                            return true;
                    }

                    out.println("Unesi veličinu majice (S, M, L, XL):");

                    String vmString = AdditionalCheck.readLineInput(in.readLine()).trim();

                    while (!vmString.equals("S") && !vmString.equals("M") && !vmString.equals("L") && !vmString.equals("XL")) {
                        out.println("Nepostojeća veličina majice !");
                        out.println("Unesi ponovo (veličina) | 0: Izlaz :");
                        vmString = AdditionalCheck.readLineInput(in.readLine()).trim();

                        if (vmString.equals("0"))
                            return true;
                    }

                    VelicinaMajice vm = VelicinaMajice.valueOf(vmString);


                    Trka trka = controller.getTrkaById(Long.parseLong(idTrke));



                    boolean izmenjena = controller.updatePrijavaUcesnik(odabranaPrijava, vm, trka);

                    if (izmenjena)
                        out.println("Uspešno izmenjena odabrana prijava !");
                    else
                        out.println("Neuspeh pri izmeni odabrane prijave !");
                }
            }
         catch (Exception e) {
            out.println(e.getMessage()+"\n");
        }

        return false;

    }
    private static PrijavaUcesnik odabirPrijaveUcesnika(Ucesnik ucesnik,PrintWriter out, BufferedReader in, Controller controller, String deoPoruke) throws Exception {
        List<PrijavaUcesnik> prijaveUcesnika = controller.getPrijaveByJMBG(ucesnik.getJMBG());


        if (prijaveUcesnika.isEmpty())
            out.println("Nemate nijednu prijavu !\n");
        else {
            out.println("Aktivne prijave:\n");
            for (int i = 0; i < prijaveUcesnika.size(); i++) {
                PrijavaUcesnik prijava = prijaveUcesnika.get(i);
                out.println("\t " + (i + 1) + ". " + prijava.getIdTrka().getNaziv() + " (" + prijava.getVelicinaMajice() + ", " + prijava.getStartniPaket() + ", " + prijava.getStartniBroj() + ")" + " - " + prijava.getIdTrka().getDatumVremeStarta());
            }
            out.println("\nUnesite trku " + deoPoruke +":");

            String odabir = in.readLine();

            int odabirInt;
            while (true) {
                try {
                    odabirInt = Integer.parseInt(odabir);
                    break;
                } catch (NumberFormatException ne) {
                    out.println("Pogrešan unos, unos mora biti ceo broj !");
                    out.println("Unesi ponovo (jednu od mogućih opcija) | 0: Izlaz:");
                    odabir = in.readLine();

                    if (odabir.equals("0"))
                        return null;
                }
            }


            return prijaveUcesnika.get(odabirInt - 1);

        }
        return null;
    }



}
