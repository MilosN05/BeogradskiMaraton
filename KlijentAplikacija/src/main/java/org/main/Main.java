package org.main;


import java.awt.desktop.SystemSleepEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ConnectException;
import java.net.Socket;


public class Main {
    public static void main(String[] args) {

        try {
            Socket serverSocket=new Socket("127.0.0.1",8000);

            BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
            BufferedReader in = new BufferedReader(new InputStreamReader(serverSocket.getInputStream()));
            PrintWriter out = new PrintWriter(serverSocket.getOutputStream(), true);



            while (true) {
                String line;

                while ((line = in.readLine()) != null) {

                    if (line.equals("kraj"))
                        return;

                    if (line.startsWith("POČETAK FAJLA")) {
                        PrintWriter pw = new PrintWriter(new File(line.substring(15)));

                        while (!line.equals("KRAJ FAJLA")) {
                            pw.println(line);
                            line = in.readLine();

                        }
                        pw.flush();
                        pw.close();
                        continue;

                    }

                    if (line.startsWith("Unesi")) {
                        break;
                    }
                    System.out.println(line);
                }

                if (line==null) {
                    System.out.println("Server se odvezao.");
                    return;
                }


                System.out.print(line);
                String response = bf.readLine();
                out.println(response);


            }



        }
        catch (ConnectException ce) {
            System.out.println("Server nije pokrenut na datoj ip adresi i portu !");
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}