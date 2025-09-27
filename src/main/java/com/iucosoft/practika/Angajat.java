
package com.iucosoft.practika;

public class Angajat {
    private String nume;
    private double sumaMaximaLunara;

    public Angajat(String nume, double sumaMaximaLunara) {
        this.nume = nume;
        this.sumaMaximaLunara = sumaMaximaLunara;
    }
    public Angajat(){
        this.nume = "";
        this.sumaMaximaLunara = 0.0;
    }
    public Angajat(String nume) {
        this.nume = nume;
    }

    public void setSumaMaximaLunara(double sumaMaximaLunara) {
        this.sumaMaximaLunara = sumaMaximaLunara;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getNume() {
        return nume;
    }

    public double getSumaMaximaLunara() {
        return sumaMaximaLunara;
    }

    @Override
    public String toString() {
        return "Angajat{" +
                "nume='" + nume + '\'' +
                ", sumaMaximaLunara=" + sumaMaximaLunara +
                '}';
    }
}

