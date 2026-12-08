package domain;

import java.time.LocalDateTime;

public class Trka {
    private long id;
    private String naziv;
    private long duzina;
    private long kapacitet;
    private long vipKapacitet;
    private LocalDateTime datumVremeStarta;

    public Trka(long id, String naziv, long duzina, long kapacitet, long vipKapacitet, LocalDateTime datumVremeStarta) {
        this.id = id;
        this.naziv = naziv;
        this.duzina = duzina;
        this.kapacitet = kapacitet;
        this.vipKapacitet = vipKapacitet;
        this.datumVremeStarta = datumVremeStarta;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public long getDuzina() {
        return duzina;
    }

    public void setDuzina(long duzina) {
        this.duzina = duzina;
    }

    public long getKapacitet() {
        return kapacitet;
    }

    public void setKapacitet(long kapacitet) {
        this.kapacitet = kapacitet;
    }

    public long getVIPkapacitet() {
        return vipKapacitet;
    }

    public void setVIPkapacitet(long vipKapacitet) {
        this.vipKapacitet = vipKapacitet;
    }

    public LocalDateTime getDatumVremeStarta() {
        return datumVremeStarta;
    }

    public void setDatumVremeStarta(LocalDateTime datumVremeStarta) {
        this.datumVremeStarta = datumVremeStarta;
    }

    @Override
    public String toString() {
        return  naziv +" (" + duzina +" km )" + " - " + datumVremeStarta + ", kapacitet: " + kapacitet + ", VIPKapacitet: " + vipKapacitet;
    }
}
