
package com.iucosoft.practika;

import java.util.List;

public class CalculatorSumaMaximaLunaraAngajati extends Angajat {
    public static double calculeazaSumaMaximaLunara(List<Angajat> angajati, List<Achizitie> achizitii) {
        double sumaMaxima = 0.0;

        for (Angajat angajat : angajati) {
            double sumaAchizitiiAngajat = achizitii.stream()
                    .filter(achizitie -> achizitie.getSubdiviziune().getAngajat().equals(angajat))
                    .mapToDouble(Achizitie::getSuma)
                    .sum();

            if (sumaAchizitiiAngajat > sumaMaxima) {
                sumaMaxima = sumaAchizitiiAngajat;
            }
        }

        return sumaMaxima;
    }
}
