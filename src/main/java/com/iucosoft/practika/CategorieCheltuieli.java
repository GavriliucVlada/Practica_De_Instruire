package com.iucosoft.practika;

public class CategorieCheltuieli {
    private String denumire;
    private String descriere;
    private double sumaMaximaLunara;

    public CategorieCheltuieli(String denumire, String descriere, double sumaMaximaLunara) {
        this.denumire = denumire;
        this.descriere = descriere;
        this.sumaMaximaLunara = sumaMaximaLunara;
    }

    public CategorieCheltuieli(){
        this.denumire = "";
        this.descriere = "";
        this.sumaMaximaLunara = 0.0;
    }

    public CategorieCheltuieli(String denumire, String descriere) {
        this.denumire = denumire;
        this.descriere = descriere;
    }

    public void setSumaMaximaLunara(double sumaMaximaLunara) {
        this.sumaMaximaLunara = sumaMaximaLunara;
    }

    public void setDescriere(String descriere) {
        this.descriere = descriere;
    }

    public void setDenumire(String denumire) {
        this.denumire = denumire;
    }

    public String getDenumire() {
        return denumire;
    }

    public String getDescriere() {
        return descriere;
    }

    public double getSumaMaximaLunara() {
        return sumaMaximaLunara;
    }

    @Override
    public String toString() {
        return "CategorieCheltuieli{" +
                "denumire='" + denumire + '\'' +
                ", descriere='" + descriere + '\'' +
                ", sumaMaximaLunara=" + sumaMaximaLunara +
                '}';
    }
}
