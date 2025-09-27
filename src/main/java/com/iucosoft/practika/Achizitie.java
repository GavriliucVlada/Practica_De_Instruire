package com.iucosoft.practika;

public class Achizitie  {
    private Subdiviziune subdiviziune;
    private String data;
    private double suma;
    private CategorieCheltuieli categorie;

    public Achizitie(CategorieCheltuieli categorie, String data, double suma, Subdiviziune subdiviziune) {
        this.categorie = categorie;
        this.data = data;
        this.suma = suma;
        this.subdiviziune = subdiviziune;
    }


    public Achizitie(){
        this.data = "";
        this.suma = 0.0;
        this.subdiviziune =  new Subdiviziune();
        this.categorie = new CategorieCheltuieli();
    }


    public Achizitie(CategorieCheltuieli categorie, Subdiviziune subdiviziune){
        this.categorie = categorie;
        this.subdiviziune = subdiviziune;
    }

    @Override
    public String toString() {
        return "Achizitie{" +
                "subdiviziune=" + subdiviziune +
                ", data='" + data + '\'' +
                ", suma=" + suma +
                ", categorie=" + categorie +
                '}';
    }

    public void setSubdiviziune(Subdiviziune subdiviziune) {
        this.subdiviziune = subdiviziune;
    }

    public void setSuma(double suma) {
        this.suma = suma;
    }

    public void setData(String data) {
        this.data = data;
    }

    public void setCategorie(CategorieCheltuieli categorie) {
        this.categorie = categorie;
    }

    public Subdiviziune getSubdiviziune() {
        return subdiviziune;
    }

    public String getData() {
        return data;
    }

    public double getSuma() {
        return suma;
    }

    public CategorieCheltuieli getCategorie() {
        return categorie;
    }

    public String getAdresa() {
        return subdiviziune.getAdresa();
    }

    public String getTelefon() {
        return subdiviziune.getTelefon();
    }

    public String getDenumire() {
        return subdiviziune.getDenumire();
    }

    public String getAngajat() {
        return subdiviziune.getAngajat().getNume();
    }

    public double getSumaMaximaLunaraAngajat() {
        return subdiviziune.getAngajat().getSumaMaximaLunara();
    }

    public String getDenumireCategorie() {
        return categorie.getDenumire();
    }

    public String getDescriereCategorie() {
        return categorie.getDescriere();
    }

    public double getSumaMaximaLunaraCategorie() {
        return categorie.getSumaMaximaLunara();
    }

}
