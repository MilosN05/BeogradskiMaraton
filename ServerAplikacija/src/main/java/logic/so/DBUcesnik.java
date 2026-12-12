package logic.so;

import domain.PrijavaUcesnik;
import domain.Trka;
import domain.Ucesnik;
import repository.DatabaseRepository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDateTime;

public class DBUcesnik {
    public static Ucesnik getUcesnikByJMBG(String JMBG, DatabaseRepository db) throws Exception{
        db.connect();

        try {
            String query = "SELECT * FROM Ucesnik WHERE JMBG=?";

            PreparedStatement preparedStatement = db.connection.prepareStatement(query);

            preparedStatement.setString(1, JMBG);

            ResultSet rs = preparedStatement.executeQuery();
            if (!rs.next())
                return null;
            return new Ucesnik(rs.getString("sifra"), rs.getString("korisnickoIme"), rs.getString("JMBG"),rs.getString("ime"),rs.getString("prezime"),rs.getString("email"));

        } catch (Exception e) {
            System.out.println("Grepka prilikom nabavljanja učesnika ...");
            throw new Exception(e);
        }
    }


    synchronized public static boolean insertUcesnik(Ucesnik ucesnik, DatabaseRepository db) throws Exception{
        db.connect();
        try {
            String query = "INSERT INTO Ucesnik VALUES (?,?,?,?,?,?)";

            PreparedStatement preparedStatement = db.connection.prepareStatement(query);



            preparedStatement.setString(1, ucesnik.getKorisnickoIme());
            preparedStatement.setString(2, ucesnik.getSifra());
            preparedStatement.setString(3, ucesnik.getJMBG());
            preparedStatement.setString(4, ucesnik.getIme());
            preparedStatement.setString(5, ucesnik.getPrezime());
            preparedStatement.setString(6,ucesnik.getEmail());

            int izvrsenje = preparedStatement.executeUpdate();

            if (izvrsenje>0) {
                db.commit();
                return true;
            }
            return false;


        } catch (Exception e) {
            System.out.println("Greška prilikom registracije korisnika, sazivanje rollback-a !");
            db.rollback();
            throw new Exception(e);
        }


    }

    public static Ucesnik logInUcesnik(String korisnickoIme, String sifra, DatabaseRepository db) throws Exception{
        db.connect();
        try {
            String query= "SELECT * FROM Ucesnik WHERE KorisnickoIme='"+ korisnickoIme+"' AND Sifra='"+sifra+"'";

            Statement st = db.connection.createStatement();

            ResultSet rs = st.executeQuery(query);

            if (!rs.next())
                return null;
            return new Ucesnik(rs.getString("sifra"), rs.getString("korisnickoIme"), rs.getString("JMBG"),rs.getString("ime"),rs.getString("prezime"),rs.getString("email"));
        } catch (Exception e) {
            throw new Exception(e);
        }
    }

}
