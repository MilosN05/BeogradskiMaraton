package logic.so;

import domain.*;
import repository.DatabaseRepository;

import javax.xml.crypto.Data;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DBPrijavaUcesnik {

    synchronized public static boolean addPrijavaUcesnik(Ucesnik ucesnik, Trka trka, VelicinaMajice vm, StartniPaket sp, DatabaseRepository db) throws Exception{
        db.connect();

        try {
            String query = "INSERT INTO PrijavaUcesnik(JMBG, idTrka,VelicinaMajice, StartniPaket) VALUES (?,?,?,?)";

            PreparedStatement preparedStatement = db.connection.prepareStatement(query);

            preparedStatement.setString(1, ucesnik.getJMBG());
            preparedStatement.setLong(2,trka.getId());
            preparedStatement.setString(3, vm.toString());
            preparedStatement.setString(4, sp.toString());

            int executedQuery= preparedStatement.executeUpdate();
            if (executedQuery==1) {
                db.commit();

            }
            return executedQuery==1;

        } catch (Exception e) {
            System.out.println("Greška prilikom dodavanja prijave učesnika, pozivanje rollback-a ...");
            db.rollback();
            throw new Exception(e);
        }
    }


    public static PrijavaUcesnik getPrijavaByUcesnikAndTrka(Ucesnik ucesnik, Trka trka, DatabaseRepository db) throws Exception {
        db.connect();

        try {
            String query = "SELECT * FROM PrijavaUcesnik WHERE JMBG=? AND idTrka=?";

            PreparedStatement preparedStatement = db.connection.prepareStatement(query);

            preparedStatement.setString(1, ucesnik.getJMBG());
            preparedStatement.setLong(2,trka.getId());

            ResultSet rs= preparedStatement.executeQuery();

            if (!rs.next())
                return null;

            long startniBroj = rs.getLong("StartniBroj");
            VelicinaMajice vm = VelicinaMajice.valueOf(rs.getString("VelicinaMajice"));
            LocalDate datumPrijave = rs.getDate("DatumPRijave").toLocalDate();
            boolean placaStartninu = rs.getBoolean("PlacaStartninu");
            StartniPaket startniPaket = StartniPaket.valueOf(rs.getString("StartniPaket"));
            LocalDate datumTrke = rs.getDate("DatumTrke").toLocalDate();

            return new PrijavaUcesnik(ucesnik,trka,startniBroj,vm,datumPrijave,placaStartninu,startniPaket,datumTrke);

        } catch (Exception e) {
            System.out.println("Grepka prilikom dodavanja prijave učesnika ...");
            throw new Exception(e);
        }
    }


    public static List<PrijavaUcesnik> getPrijaveByJMBG(String JMBG, DatabaseRepository db) throws Exception {
        db.connect();
        List<PrijavaUcesnik> prijaveUcesnika = new ArrayList<>();
        try {
            String query = "SELECT * FROM PrijavaUcesnik PU JOIN Trka T ON  (PU.idTrka = T.id) WHERE JMBG=? ";

            PreparedStatement preparedStatement = db.connection.prepareStatement(query);

            preparedStatement.setString(1, JMBG);

            ResultSet rs= preparedStatement.executeQuery();

            while (rs.next()) {
                Trka trka = new Trka(rs.getLong("idTrka"), rs.getString("naziv"),rs.getLong("duzina"),rs.getLong("kapacitet"),rs.getLong("VipKapacitet"), rs.getTimestamp("datumVremeStarta").toLocalDateTime());
                long startniBroj = rs.getLong("StartniBroj");
                VelicinaMajice vm = VelicinaMajice.valueOf(rs.getString("VelicinaMajice"));
                LocalDate datumPrijave = rs.getDate("DatumPRijave").toLocalDate();
                boolean placaStartninu = rs.getBoolean("PlacaStartninu");
                StartniPaket startniPaket = StartniPaket.valueOf(rs.getString("StartniPaket"));
                LocalDate datumTrke = rs.getDate("DatumTrke").toLocalDate();

                prijaveUcesnika.add(new PrijavaUcesnik(trka,startniBroj,vm,datumPrijave,placaStartninu,startniPaket,datumTrke));
            }
            return prijaveUcesnika;


        } catch (Exception e) {
            System.out.println("Grepka prilikom pribavljanja prijava učesnika ...");
            throw new Exception(e);
        }
    }

}
