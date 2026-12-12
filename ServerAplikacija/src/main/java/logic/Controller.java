package logic;

import com.mysql.cj.protocol.a.DebugBufferingPacketReader;
import domain.*;
import logic.so.DBPrijavaUcesnik;
import logic.so.DBTrka;
import logic.so.DBUcesnik;
import repository.DatabaseRepository;

import java.util.List;


public class Controller {
    private final DatabaseRepository databaseRepository;

    public Controller() throws Exception{
        databaseRepository = new DatabaseRepository("db.properties");
    }

    public List<Trka> getAllTrka() throws Exception {
        return DBTrka.getAllTrka(databaseRepository);
    }

    public Ucesnik getUcesnikByJMBG(String JMBG) throws  Exception {
        return DBUcesnik.getUcesnikByJMBG(JMBG,databaseRepository);
    }

    public boolean insertUcesnik(Ucesnik ucesnik) throws Exception{
        return DBUcesnik.insertUcesnik(ucesnik,databaseRepository);
    }

    public Ucesnik logInUcesnik(String korisnickoIme, String sifra) throws Exception {
        return DBUcesnik.logInUcesnik(korisnickoIme,sifra,databaseRepository);
    }


    public Trka getTrkaById(long id) throws  Exception {
        return DBTrka.getTrkaById(id,databaseRepository);
    }

    public boolean addPrijavaUcesnik(Ucesnik ucesnik, Trka trka, VelicinaMajice vm, StartniPaket sp) throws Exception {
        return DBPrijavaUcesnik.addPrijavaUcesnik(ucesnik,trka,vm,sp,databaseRepository);
    }

    public boolean deletePrijavaUcesnik(PrijavaUcesnik pu) throws Exception {
        return DBPrijavaUcesnik.deletePrijavaUcesnik(pu,databaseRepository);
    }

    public PrijavaUcesnik getPrijavaByUcesnikAndTrka(Ucesnik ucesnik, Trka trka) throws Exception{
        return DBPrijavaUcesnik.getPrijavaByUcesnikAndTrka(ucesnik,trka,databaseRepository);
    }

    public List<PrijavaUcesnik> getPrijaveByJMBG(String JMBG) throws Exception {
        return DBPrijavaUcesnik.getPrijaveByJMBG(JMBG,databaseRepository);
    }

    synchronized public boolean updatePrijavaUcesnik(PrijavaUcesnik pu, VelicinaMajice vm, Trka trka) throws Exception{
        return DBPrijavaUcesnik.updatePrijavaUcesnik(pu,vm,trka,databaseRepository);

    }

}
