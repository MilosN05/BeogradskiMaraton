package org.main;


import com.mysql.cj.jdbc.SuspendableXAConnection;
import domain.*;
import logic.Controller;
import logic.so.additional.AdditionalCheck;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {


        try {
            KreiranjeNiti kn = new KreiranjeNiti();
            kn.pocniKreiranje(8000);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


    }
}


class KreiranjeNiti {

    List<ObradaNiti> on;
    ServerSocket ss;
    Controller controller;

    KreiranjeNiti() throws Exception{
        on = new ArrayList<>();
        controller = new Controller();
    }

    void pocniKreiranje(int port) throws Exception{
        ss = new ServerSocket(port);

        System.out.println("Upaljen server, čekanje na klijente ...");

        while (true) {

            Socket clientSocket = ss.accept();
            ObradaNiti onc = new ObradaNiti(this,clientSocket);
            System.out.println("Prikljucio se korisnik ...");
            on.add(onc);

        }
    }


}



class ObradaNiti extends Thread{
    Socket socketK;
    KreiranjeNiti kn;
    String ime;
    BufferedReader in;
    PrintWriter out;
    Stanje trenutnoStanje;

    ObradaNiti(KreiranjeNiti kn, Socket socketK) {
        this.socketK=socketK;
        this.kn=kn;

        start();
    }

    @Override
    public void run() {
        try {
            in = new BufferedReader(new InputStreamReader(socketK.getInputStream()));
            out = new PrintWriter(socketK.getOutputStream(), true);

//            out.println("Unesi ime: ");
//            ime = in.readLine();

//            if (ime == null || ime.equalsIgnoreCase("")) {
//                out.println("Uneli ste prazan string, obustavljam konekciju !");
//                return;
//            }

            trenutnoStanje=Stanje.MENI_GOSTA;
            out.println("Dobrodošao, uspešno si se povezao na server !");
            while (trenutnoStanje!=Stanje.EXIT) {
//                String odgovor =in.readLine();
////                System.out.println(odgovor);
//                int odgovorN =-1;
//                try {
//                    odgovorN=Integer.parseInt(odgovor);
//                }
//                catch (Exception ex) {
//                    out.println("Moraju se uneti samo brojevi od 1-5 ili eventualno 0 za izlaz !");
//                    break;
//                }
//
//                switch (odgovorN) {
//                    case 1: {
//                        out.println("Polumaraton (21 km) – subota, 17.04.2027. u 09:00, broj mesta: 30");
//                        out.println("Trka na 10 km – subota, 17.04.2027. u 18:00, broj mesta: 40;");
//                        out.println("Maraton (42 km) – nedelja, 18.04.2027. u 08:00, broj mesta: 20\n");
//                    }
//                }

                switch (trenutnoStanje) {
                    case MENI_GOSTA -> {
                        out.println("\t\t\t\t\t\t\tGLAVNI MENI (GOST)\n\t1: Slobodna mesta | 2: Brza prijava | 3: Dosadašnje prjiave | 4: Registracija  | 5: Login | 0: Izlaz\n");
                        String odgovorKorisnik = in.readLine();
                        int odgovorKorisnikInt = Integer.parseInt(odgovorKorisnik);

                        opcijeGMSwitch:
                        switch (odgovorKorisnikInt) {
                            case 1: {

                                try {
                                    List<Trka> trke = kn.controller.getAllTrka();
                                    for (Trka trka:trke) {
                                        out.println(trka);

                                    }

                                    out.println("");
                                } catch (Exception e) {
                                    out.println(e.getMessage()+"\n");
                                }

                            }
                            break;

                            case 2: {
                                out.println("Unesi ime:\n");
                                String ime = in.readLine();
                                out.println("Unesi prezime:\n");
                                String prezime = in.readLine();
                                out.println("Unesi JMBG:\n");

                                String JMBG = in.readLine();


                                while (!AdditionalCheck.checkJMBG(JMBG)) {
                                    out.println("JMBG mora da sadrži 13 karaktera, prva dva su dani, druga dva mesec, naredna tri godina rođenja osobe !");
                                    out.println("Unesi ponovo (JMBG) | 0: Izlaz :\n");
                                    JMBG = in.readLine();
                                    if (JMBG.equals("0")) {
                                        break opcijeGMSwitch;
                                    }
                                }



                                out.println("Unesi email:\n");
                                String email = in.readLine();


                                while (!AdditionalCheck.checkEmail(email)) {
                                    out.println("Neodgovarajuća forma email-a !");
                                    out.println("Unesi ponovo (email) | 0: Izlaz :\n");
                                    email = in.readLine();
                                    if (email.equals("0"))
                                        break opcijeGMSwitch;
                                }


                                out.println("Trka (1 - Maraton | 2 - Trka na 10 km | 3 - Polumaraton)\n");
                                String idTrke = in.readLine();


                                while (!idTrke.equals("1") && !idTrke.equals("2") && !idTrke.equals("3")) {
                                    out.println("ID maratona neodgovarajući !");
                                    out.println("Unesi ponovo (ID) | 0: Izlaz :\n");
                                    idTrke = in.readLine();
                                    if (idTrke.equals("0"))
                                        break opcijeGMSwitch;
                                }

                                out.println("Izaberi veličinu majice (S, M, L, XL):\n");

                                String vmString = in.readLine();
                                while (!vmString.equals("S") && !vmString.equals("M") && !vmString.equals("L") && !vmString.equals("XL")) {
                                    out.println("Nepostojeća veličina majice !");
                                    out.println("Unesi ponovo (veličina) | 0: Izlaz :\n");
                                    vmString = in.readLine();
                                    if (vmString.equals("0"))
                                        break opcijeGMSwitch;
                                }

                                VelicinaMajice vm = VelicinaMajice.valueOf(vmString);

                                ///Kreiraj getByIdUcesnik i proveri ime prezime i JMBG da li se slazu i da li postoji takav korisnik u bazi
                                try {
                                    Ucesnik ucesnikPoJMBG = kn.controller.getUcesnikByJMBG(JMBG);

                                    if (!ucesnikPoJMBG.getIme().equals(ime) || !ucesnikPoJMBG.getPrezime().equals(prezime)) {
                                        out.println("Ime i prezime ne odgovaraju unetom JMBG-u, prekidamo izršavanje prijave !\n");
                                        break opcijeGMSwitch;
                                    }


                                ///Opciono pribavi objekat trke sa datim id trke
                                    Trka trka = null;

                                    trka = kn.controller.getTrkaById(Long.parseLong(idTrke));
                                    /// Na kraju pozovi operaciju za kreiranje unosa prijave

                                    boolean dodanaPrijava = kn.controller.addPrijavaUcesnik(ucesnikPoJMBG,trka,vm);

                                    if (!dodanaPrijava) {
                                        out.println("Neuspeh u dodavanju prijave, molimo Vas ponovite ponovo kasnije !\n");
                                        break opcijeGMSwitch;
                                    }

                                    ///Na kraju posalji txt file ili stagod to cemo da smislimo korisniku da je uspesno kreirana prijava


                                    PrijavaUcesnik prijavaUcesnik = kn.controller.getPrijavaByUcesnikAndTrka(ucesnikPoJMBG,trka);
                                    out.println("Prijava je uspešna. Potvrda je sačuvana.");
                                    out.println("POČETAK FAJLA: potvrda_"+ucesnikPoJMBG.getJMBG() + "_"+prijavaUcesnik.getStartniBroj()+".txt" );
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
                                    out.println(""); // your existing end-of-block empty line



                                } catch (Exception e) {
                                    out.println(e.getMessage()+"\n");
                                }
                                break;
                            }


                            case 3: {
                                try {

                                    out.println("Unesi JMBG:\n");
                                    String JMBG = in.readLine();


                                    while (!AdditionalCheck.checkJMBG(JMBG)) {
                                        out.println("JMBG mora da sadrži 13 karaktera, prva dva su dani, druga dva mesec, naredna tri godina rođenja osobe !");
                                        out.println("Unesi ponovo (JMBG) | 0: Izlaz :\n");
                                        JMBG = in.readLine();
                                        if (JMBG.equals("0")) {
                                            break opcijeGMSwitch;
                                        }
                                    }



                                    out.println("Unesi email:\n");
                                    String email = in.readLine();


                                    while (!AdditionalCheck.checkEmail(email)) {
                                        out.println("Neodgovarajuća forma email-a !");
                                        out.println("Unesi ponovo (email) | 0: Izlaz :\n");
                                        email = in.readLine();
                                        if (email.equals("0"))
                                            break opcijeGMSwitch;
                                    }


                                    Ucesnik ucesnikPoJMBG = kn.controller.getUcesnikByJMBG(JMBG);
                                    System.out.println(ucesnikPoJMBG);
                                    if (!ucesnikPoJMBG.getEmail().equals(email) ) {
                                        out.println("Email-u korisnika ne odgovara JMBG, pokušajte ponovo !\n");
                                        break opcijeGMSwitch;
                                    }

                                    List<PrijavaUcesnik> prijaveUcesnika = kn.controller.getPrijaveByJMBG(JMBG);

                                    for (int i =0;i<prijaveUcesnika.size();i++) {
                                        LocalDateTime datumVremeStarta = prijaveUcesnika.get(i).getIdTrka().getDatumVremeStarta();
                                        LocalDateTime sada = LocalDateTime.now();

                                        long preostaloSati =Duration.between(sada,datumVremeStarta).toHours();

                                        StatusPrijave status = null;
                                        if (preostaloSati<48)
                                            status=StatusPrijave.ZAKLJUCANA;
                                        else if (sada.isAfter(datumVremeStarta))
                                            status=StatusPrijave.ZAVRSENA;
                                        else
                                            status=StatusPrijave.U_OBRADI;
                                        System.out.println(status);

                                        out.println((i+1)+".    Naziv: " + prijaveUcesnika.get(i).getIdTrka().getNaziv());
                                        out.println("Datum i vreme starta:" + datumVremeStarta);
                                        out.println("Veličina majice: " + prijaveUcesnika.get(i).getVelicinaMajice());
                                        out.println("Status prijave:" + status);
                                    }

                                    out.println("");
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }

                                break;
                            }

                            case 0:
                                trenutnoStanje=Stanje.EXIT;
                                break;
                        }



                    }
                }



            }
            out.println("kraj");

            in.close();
            out.close();
            socketK.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}