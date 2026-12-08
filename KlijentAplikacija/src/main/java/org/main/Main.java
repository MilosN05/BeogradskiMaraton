package org.main;


import java.awt.desktop.SystemSleepEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;


public class Main {
    public static void main(String[] args) {

        try {
            Socket serverSocket=new Socket("127.0.0.1",8000);

            BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
            BufferedReader in = new BufferedReader(new InputStreamReader(serverSocket.getInputStream()));
            PrintWriter out = new PrintWriter(serverSocket.getOutputStream(), true);



            System.out.println("\n" + in.readLine() + "\n");

            while (true) {




                System.out.println("Čekamo da server pošalje odgovor ...\n");
                String odgovorServera = in.readLine();

                while (!odgovorServera.equalsIgnoreCase("")) {
                    System.out.println(odgovorServera);

                    if (odgovorServera.equals("kraj"))
                        return;

                    if (odgovorServera.startsWith("POČETAK FAJLA")) {
                        PrintWriter pw = new PrintWriter(new File(odgovorServera.substring(15)));

                        while (!odgovorServera.equalsIgnoreCase("")) {
                            pw.println(odgovorServera);
                            odgovorServera=in.readLine();

                        }
                        pw.flush();
                        pw.close();

                    }
                    odgovorServera=in.readLine();
                }
                System.out.println();

                String odgovor = bf.readLine();
                out.println(odgovor);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}