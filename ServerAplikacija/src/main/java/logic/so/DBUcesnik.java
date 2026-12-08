package logic.so;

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
}
