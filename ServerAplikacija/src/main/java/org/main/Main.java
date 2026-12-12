package org.main;


import domain.*;
import logic.Controller;
import logic.so.additional.AdditionalCheck;
import logic.so.mm.OutM;
import logic.so.mm.SMOptions;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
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
    Ucesnik ucesnikA;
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


            trenutnoStanje=Stanje.MENI_GOSTA;
            out.println("Dobrodošao, uspešno si se povezao na server !\n\n");

            try {
                while (trenutnoStanje != Stanje.EXIT) {

                    switch (trenutnoStanje) {
                        case MENI_GOSTA -> {

                            int odgovorKorisnikInt = OutM.userMenu(out,in,"GOST");

                            switch (odgovorKorisnikInt) {
                                case 1:
                                    SMOptions.prikaziSlobodnaMesta(out,kn.controller);
                                    break;



                                case 2: {
                                    boolean korisnikSazvaoPrevremenIzlaz =SMOptions.prijaviOsobuNaTrku(ucesnikA,out,in,kn.controller);
                                    break;
                                }


                                case 3: {
                                    boolean korisnikSazvaoPrevremenIzlaz = SMOptions.dosadasnjePrijave(ucesnikA,out,in,kn.controller);
                                    break;
                                }


                                case 4: {
                                    boolean korisnikSazvaoPrevremenIzlaz =SMOptions.registracijaKorisnika(out,in,kn.controller);
                                    break;
                                }

                                case 5: {

                                    ucesnikA=SMOptions.logovanjeKorisnika(out,in,kn.controller);
                                    if (ucesnikA!=null)
                                        trenutnoStanje=Stanje.MENI_KORISNIKA;
                                    break;
                                }

                                case 0:
                                    trenutnoStanje = Stanje.EXIT;
                                    break;
                            }


                        }
                        case MENI_KORISNIKA -> {
                            int odgovorKorisnikInt =OutM.userMenu(out,in, ucesnikA.getIme() + " " + ucesnikA.getPrezime() + " | " + ucesnikA.getKorisnickoIme());

                            switch (odgovorKorisnikInt) {
                                case 1: {
                                    SMOptions.prikaziSlobodnaMesta(out,kn.controller);
                                    break;
                                }
                                case 2: {
                                    SMOptions.prijaviOsobuNaTrku(ucesnikA,out,in,kn.controller);
                                    break;
                                }

                                case 3: {
                                    boolean korisnikSazvaoPrevremenIzlaz =SMOptions.dosadasnjePrijave(ucesnikA,out,in,kn.controller);
                                    break;
                                }

                                case 4: {
                                    boolean  korisnikSazvaoPrevremenIzlaz = SMOptions.izmenaPrijaveNaTrku(ucesnikA, out,in, kn.controller);


                                    break;
                                }

                                case 5: {

                                    boolean korisnikSazvaoPrevremenIzlaz =SMOptions.odjavljivanjeOdTrke(ucesnikA,out,in,kn.controller);

                                    break;
                                }

                                case 6: {
                                    ucesnikA=null;
                                    trenutnoStanje=Stanje.MENI_GOSTA;

                                    out.println("Uspešno ste se odjavili !\n");
                                    break;
                                }

                                case 0: {
                                    trenutnoStanje = Stanje.EXIT;
                                    break;
                                }

                            }
                        }
                    }
                }
            }
            catch (NullPointerException e) {
                System.out.println("Klijent se najverovatnije na silu ugasio ili je uneo prazan odgovor !");
                out.println("Uneo si prazan odgovor !");
            }

            catch (IOException ex) {
                ex.printStackTrace();
            }

            catch (Exception ex) {
                System.out.println("Najverovatnije nije uspostavljen tok za slanje ili prijem podataka !\n"+ex.getMessage());

            }

            finally {
                out.println("kraj");
                in.close();
                out.close();
                socketK.close();
            }





        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}