package test;

import javax.swing.SwingUtilities;
import nezet.KincsesLadaGuiNezet;

public class GuiNezetTest {
    public static void main(String[] args) {
        /* EDT: Event Dispatch Thread , mindig itt kell Swing GUI műveleteket végezni*/
        SwingUtilities.invokeLater(() -> {
            KincsesLadaGuiNezet nezet = new KincsesLadaGuiNezet();
            nezet.setVisible(true);

            // Külön metódusok hívása EDT-n belül
            testSzovegBeallitas(nezet);
            testAranyRadioButtonClick(nezet);
            testEzustRadioButtonClick(nezet);
            testBronzRadioButtonClick(nezet);
        });
    }
    
    private static void testSzovegBeallitas(KincsesLadaGuiNezet nezet) {
        String vart = "Teszt üzenet";
        nezet.getLblVissza().setText(vart);
        String kapott = nezet.getLblVissza().getText();
        assert kapott.equals(vart) : "Visszajelzés beállítása nem sikerült!";
    }

    private static void testAranyRadioButtonClick(KincsesLadaGuiNezet nezet) {
        boolean kivalasztva = false;
        nezet.getRdbArany().doClick();
        kivalasztva = nezet.getRdbArany().isSelected();
        assert kivalasztva : "nincs kiválasztva az ARANY gomb!";
    }
    
    private static void testEzustRadioButtonClick(KincsesLadaGuiNezet nezet) {
        boolean kivalasztva = false;
        nezet.getRdbEzust().doClick();
        kivalasztva = nezet.getRdbEzust().isSelected();
        assert kivalasztva : "nincs kiválasztva az EZÜST gomb!";
    }
    
    private static void testBronzRadioButtonClick(KincsesLadaGuiNezet nezet) {
        boolean kivalasztva = false;
        nezet.getRdbBronz().doClick();
        kivalasztva = nezet.getRdbBronz().isSelected();
        assert kivalasztva : "nincs kiválasztva az BRONZ gomb!";
    }
}
