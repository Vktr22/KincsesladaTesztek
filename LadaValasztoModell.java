package modell;

import java.util.Arrays;

public class LadaValasztoModell {
    public static final int LADA_DB = 3;
    private Lada[] ladak;

    public LadaValasztoModell() {
        ladak = new Lada[LADA_DB];
        ladak[0] = new Lada("arany", "Én rejtem a kincset!");
        ladak[1] = new Lada("ezüst", "NEM én rejtem a kincset!", true);
        ladak[2] = new Lada("bronz", "Az arany hazudik!");
    }
    
    /* SETTEREK esetén megoldás:
    másolat visszaadása */
    
    public Lada melyik(int ladaIndex){
        if(ladaIndex < 0 || ladaIndex >= LADA_DB){
            throw new IllegalArgumentException("nem létező lda!");
        }
        /* sajna ez is setter */
        Lada ujLada = ladak[ladaIndex];
        
        /* ez már egy mély másolat (deep copy): */
        ujLada = new Lada("", "");
        ujLada.setAnyag(ladak[ladaIndex].getAnyag());
        ujLada.setFelirat(ladak[ladaIndex].getFelirat());
        
        return ujLada;
    }

    
    public Lada[] getLadak() {
        /* ez VALÓJÁBAN SETTER */
        //return ladak;

        /* ez már másolat: */
        return Arrays.copyOf(ladak, LADA_DB);
    }
}
