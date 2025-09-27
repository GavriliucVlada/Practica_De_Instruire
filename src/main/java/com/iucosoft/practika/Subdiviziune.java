package com.iucosoft.practika;

public class Subdiviziune {
    private String denumire;
    private String adresa;
    private String telefon;
    private Angajat angajat;

    public Subdiviziune(String denumire, String adresa, String telefon, Angajat angajat) {
        this.denumire = denumire;
        this.adresa = adresa;
        this.telefon = telefon;
        this.angajat = angajat;
    }

    public Subdiviziune(String denumire, String adresa, Angajat angajat) {
        this.denumire = denumire;
        this.adresa = adresa;
        this.angajat = angajat;
    }


    public Subdiviziune(){
        this.denumire = "";
        this.adresa = "";
        this.telefon = "";
        this.angajat = new Angajat();
    }

    public void setDenumire(String denumire) {
        this.denumire = denumire;
    }

    public void setAngajat(Angajat angajat) {
        this.angajat = angajat;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public String getDenumire() {
        return denumire;
    }

    public String getAdresa() {
        return adresa;
    }

    public String getTelefon() {
        return telefon;
    }

    public Angajat getAngajat() {
        return angajat;
    }

    @Override
    public String toString() {
        return "Subdiviziune{" +
                "denumire='" + denumire + '\'' +
                ", adresa='" + adresa + '\'' +
                ", telefon='" + telefon + '\'' +
                ", angajat=" + angajat +
                '}';
    }
}
