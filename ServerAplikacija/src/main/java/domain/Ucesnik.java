package domain;

public class Ucesnik {
    private String korisnickoIme;
    private String sifra;
    private String JMBG;
    private String ime;
    private String prezime;
    private String email;

    public Ucesnik(String sifra, String korisnickoIme, String JMBG, String ime, String prezime, String email) {
        this.sifra = sifra;
        this.korisnickoIme = korisnickoIme;
        this.JMBG = JMBG;
        this.ime = ime;
        this.prezime = prezime;
        this.email = email;
    }

    public Ucesnik(String JMBG, String ime, String prezime, String email) {

        this.JMBG = JMBG;
        this.ime = ime;
        this.prezime = prezime;
        this.email = email;
    }

    public String getKorisnickoIme() {
        return korisnickoIme;
    }

    public void setKorisnickoIme(String korisnickoIme) {
        this.korisnickoIme = korisnickoIme;
    }

    public String getSifra() {
        return sifra;
    }

    public void setSifra(String sifra) {
        this.sifra = sifra;
    }

    public String getJMBG() {
        return JMBG;
    }

    public void setJMBG(String JMBG) {
        this.JMBG = JMBG;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Ucesnik{" +
                "ime='" + ime + '\'' +
                ", prezime='" + prezime + '\'' +
                ", email='" + email + '\'' +
                ", JMBG='" + JMBG + '\'' +
                '}';
    }
}
