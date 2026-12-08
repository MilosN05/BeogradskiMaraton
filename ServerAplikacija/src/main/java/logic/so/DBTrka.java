package logic.so;

import domain.Trka;
import domain.Ucesnik;
import repository.DatabaseRepository;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DBTrka {


    public static List<Trka> getAllTrka(DatabaseRepository db) throws Exception{
        db.connect();
        List<Trka> trke = new ArrayList<>();

        try {
            String query = "SELECT * FROM Trka";

            Statement statement = db.connection.createStatement();

            ResultSet rs = statement.executeQuery(query);

            while (rs.next()) {

                long id = rs.getLong("id");
                String naziv = rs.getString("naziv");
                long duzina = rs.getLong("duzina");
                long kapacitet = rs.getLong("kapacitet");
                long vipKapacitet = rs.getLong("vipKapacitet");
                LocalDateTime datumVremeStarta = rs.getTimestamp("datumVremeStarta").toLocalDateTime();


                Trka trka = new Trka(id,naziv,duzina,kapacitet,vipKapacitet,datumVremeStarta);
                trke.add(trka);

            }

                } catch (Exception e) {
            System.out.println("Grepka prilikom nabavljanja trka ...");
            throw new Exception(e);
        }
        return trke;
    }


    public static Trka getTrkaById(long id, DatabaseRepository db) throws Exception{
        db.connect();

        try {
            String query = "SELECT * FROM Trka WHERE id=?";

            PreparedStatement preparedStatement = db.connection.prepareStatement(query);

            preparedStatement.setLong(1, id);

            ResultSet rs = preparedStatement.executeQuery();
            if (!rs.next())
                return null;
            return new Trka(id, rs.getString("naziv"),rs.getLong("duzina"),rs.getLong("kapacitet"),rs.getLong("VipKapacitet"), rs.getTimestamp("datumVremeStarta").toLocalDateTime());

        } catch (Exception e) {
            System.out.println("Greska prilikom nabavljanja trke ...");
            throw new Exception(e);
        }
    }
}
