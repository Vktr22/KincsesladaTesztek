package test;

import modell.Lada;

public class MockLadaProgramVezerlo {
    private MockLadaValasztoModell modell;

    public MockLadaProgramVezerlo() {
        this.modell = new MockLadaValasztoModell();
    }
        
    void tesztek(){
        Lada lada = null;
        System.out.println("teszteset: kiválasztjuk a kincset");
        lada = modell.valasztKincsesLadat();
        assert lada.isKincs() : "nincs jó helyen a kincs!";
        
        System.out.println("teszteset: nem a kincset választjuk");
        lada = modell.valasztNemKincsesLadat();
        assert !lada.isKincs() : "nincs jó helyen a kincs!";
    }
    
    public static void main(String[] args) {
        new MockLadaProgramVezerlo().tesztek();
    }
}
