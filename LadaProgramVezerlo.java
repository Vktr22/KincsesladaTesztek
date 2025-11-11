package vezerlo;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import modell.Lada;
import modell.LadaValasztoModell;
import nezet.KincsesLadaGuiNezet;

public class LadaProgramVezerlo {
    private LadaValasztoModell modell;
    private KincsesLadaGuiNezet nezet;
    
    private JRadioButton[] rdbs;
    private JLabel[] lbls;

    public LadaProgramVezerlo(LadaValasztoModell modell, KincsesLadaGuiNezet nezet) {
        this.modell = modell;
        this.nezet = nezet;
        
        rdbs = new JRadioButton[LadaValasztoModell.LADA_DB];
        rdbs[0] = nezet.getRdbArany();
        rdbs[1] = nezet.getRdbEzust();
        rdbs[2] = nezet.getRdbBronz();
        
        lbls = new JLabel[LadaValasztoModell.LADA_DB];
        lbls[0] = nezet.getLblFeliratArany();
        lbls[1] = nezet.getLblFeliratEzust();
        lbls[2] = nezet.getLblFeliratBronz();
        
        Lada[] rokarudi = modell.getLadak();
        /* ez a modell ládáit állítja */
        rokarudi[0] = new Lada("nincs is", "???");
        
        Lada egyLada = modell.melyik(0);
        egyLada.setAnyag("rókarudi");
    }
    
    public void inicializalas(){
        JLabel lblLeiras = nezet.getLblLeiras();
        String html = "<html><b>Válassz egy ládát</b>, amelyikben szerinted a kincs van!\n" +
                    "<br>Csak az egyik felirat igaz,a többi haszudik!\n" +
                    "<p> Melyik láda rejti a kincset?\n" +
                    "<p style=\"color:red;\"><b>Vigyázz, a válaszodat nem módosíthatod!</b>";
        lblLeiras.setText(html);
        
        for (int i = 0; i < rdbs.length; i++) {
            final int index = i;//immutábilis (végleges cáltozó, i értéke változik!!!)
            JRadioButton rdb = rdbs[i];
            rdb.setText(modell.melyik(i).getAnyag());
            
            rdb.addActionListener((ActionEvent e) -> {
                ladaValasztas(index);
            });
            
            JLabel lbl = lbls[i];
            lbl.setText(modell.melyik(i).getFelirat());
        }
    }
    
    /* ne névvel hivatkozzunk, mert változásnál, lokalizációnál nem fog működni!!! */
    /* lehetne setActionCommand, ami String- értéket rak az oibjektumra, 
    onnan az lesz a getActioönCommand értéke:
    rdbs[i].setActionCommand(String.valueOf(i));
    int index = Integer.parseInt(e.getActionCommand());
    */
    public void ladaValasztas(int index) {
        Lada lada = modell.melyik(index);
        nezet.getLblVissza().setText(eredmeny(lada));
        setRdbsInaktiv();
    }

    public String eredmeny(Lada lada) {
        String vissza = "Gratulálok, eltaláltad!";
        vissza = lada.isKincs() ? vissza : "Sajnos nem talált!";
        return vissza;
    }

    private void setRdbsInaktiv() {
        for (int i = 0; i < rdbs.length; i++) {
            rdbs[i].setEnabled(false);
        }
    }
}
