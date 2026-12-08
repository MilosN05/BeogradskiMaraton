package repository;

import java.io.FileInputStream;
import java.sql.*;
import java.util.Properties;

public class DatabaseRepository {
    public Connection connection;
    public Properties properties;

    public DatabaseRepository(String filePath) throws Exception{
        properties = new Properties();
        properties.load(new FileInputStream(filePath));
    }


    public void connect() throws SQLException {
        try {
            if (connection!=null && !connection.isClosed())
                return;

            String url = properties.getProperty("url");
            String user = properties.getProperty("user");
            String password = properties.getProperty("password");

            connection = DriverManager.getConnection(url,user,password);
            connection.setAutoCommit(false);

            System.out.println("Uspešno uspostavljena veza sa bazom !");
        } catch (SQLException e) {
            System.out.println("Došlo je do greške prilikom povezivanja sa bazom !");
            throw new SQLException(e);
        }
    }

    public void disconnect() throws SQLException {
        try {
            if (connection==null || connection.isClosed())
                return;

            connection.close();

            System.out.println("Uspešno odvezivanje od baze !");
        } catch (SQLException e) {
            System.out.println("Došlo je do greške prilikom odvezivanja od baze !");
            throw new SQLException(e);
        }
    }

    public void commit() throws SQLException {
        try {
            if (connection==null || connection.isClosed())
                return;

            connection.commit();

            System.out.println("Uspešno izvršen commit !");
        } catch (SQLException e) {
            System.out.println("Došlo je do greške prilikom commit-ovanja!");
            throw new SQLException(e);
        }
    }

    public void rollback() throws SQLException {
        try {
            if (connection==null || connection.isClosed())
                return;

            connection.rollback();

            System.out.println("Uspešno izvršen rollback !");
        } catch (SQLException e) {
            System.out.println("Došlo je do greške prilikom rollback-ovanja!");
            throw new SQLException(e);
        }
    }






}
