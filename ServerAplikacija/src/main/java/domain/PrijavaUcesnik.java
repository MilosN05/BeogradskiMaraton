package domain;

import java.time.LocalDate;

public class PrijavaUcesnik {
    private Ucesnik JMBG;
    private Trka idTrka;
    private long startniBroj;
    private VelicinaMajice velicinaMajice;
    private LocalDate datumPrijave;
    private boolean placaStartninu;
    private StartniPaket startniPaket;
    private LocalDate datumTrke;

    public PrijavaUcesnik(Ucesnik JMBG, Trka idTrka, long startniBroj, VelicinaMajice velicinaMajice, LocalDate datumPrijave, boolean placaStartninu, StartniPaket startniPaket,LocalDate datumTrke) {
        this.JMBG = JMBG;
        this.idTrka = idTrka;
        startniBroj = this.startniBroj;
        this.velicinaMajice = velicinaMajice;
        this.datumPrijave = datumPrijave;
        this.placaStartninu = placaStartninu;
        this.startniPaket = startniPaket;
        this.datumTrke = datumTrke;
    }

    public PrijavaUcesnik(Trka idTrka, long startniBroj, VelicinaMajice velicinaMajice, LocalDate datumPrijave, boolean placaStartninu, StartniPaket startniPaket,LocalDate datumTrke) {

        this.idTrka = idTrka;
        startniBroj = this.startniBroj;
        this.velicinaMajice = velicinaMajice;
        this.datumPrijave = datumPrijave;
        this.placaStartninu = placaStartninu;
        this.startniPaket = startniPaket;
        this.datumTrke = datumTrke;
    }

    public Ucesnik getJMBG() {
        return JMBG;
    }

    public void setJMBG(Ucesnik JMBG) {
        this.JMBG = JMBG;
    }

    public Trka getIdTrka() {
        return idTrka;
    }

    public void setIdTrka(Trka idTrka) {
        this.idTrka = idTrka;
    }

    public long getStartniBroj() {
        return startniBroj;
    }

    public void setStartniBroj(long startniBroj) {
        startniBroj = startniBroj;
    }

    public VelicinaMajice getVelicinaMajice() {
        return velicinaMajice;
    }

    public void setVelicinaMajice(VelicinaMajice velicinaMajice) {
        this.velicinaMajice = velicinaMajice;
    }

    public LocalDate getDatumPrijave() {
        return datumPrijave;
    }

    public void setDatumPrijave(LocalDate datumPrijave) {
        this.datumPrijave = datumPrijave;
    }

    public boolean isPlacaStartninu() {
        return placaStartninu;
    }

    public void setPlacaStartninu(boolean placaStartninu) {
        this.placaStartninu = placaStartninu;
    }


    public StartniPaket getStartniPaket() {
        return startniPaket;
    }

    public void setStartniPaket(StartniPaket startniPaket) {
        this.startniPaket = startniPaket;
    }

    public LocalDate getDatumTrke() {
        return datumTrke;
    }

    public void setDatumTrke(LocalDate datumTrke) {
        this.datumTrke = datumTrke;
    }
}
