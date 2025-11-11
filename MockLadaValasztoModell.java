package test;

import modell.Lada;

class MockLadaValasztoModell {
    public Lada valasztKincsesLadat(){
        return new Lada("ezüst", "NEM én rejtem a kincset!", true);
    }
    
    public Lada valasztNemKincsesLadat(){
        return new Lada("arany", "Én rejtem a kincset!", false);
    }
}
