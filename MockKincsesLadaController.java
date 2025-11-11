package bemutato;

import nezet.KincsesLadaGuiNezet;

public class MockKincsesLadaController {
    private final KincsesLadaGuiNezet nezet;
    
    public MockKincsesLadaController(KincsesLadaGuiNezet nezet) {
        this.nezet = nezet;
        nezet.getLblLeiras().setText("<html>Lehet használni a nézetet,<br>de csak demo"
                + "<p style='color: red'>nincs háttér logika!!");
        initEvents();
    }

    private void initEvents() {
        nezet.getRdbArany().addActionListener(e -> nezet.getLblVissza().setText("Nem talált!"));
        nezet.getRdbEzust().addActionListener(e -> nezet.getLblVissza().setText("Talált!"));
        nezet.getRdbBronz().addActionListener(e -> nezet.getLblVissza().setText("Nem talált!"));
    }
    
    public static void main(String[] args) {
        KincsesLadaGuiNezet nezet = new KincsesLadaGuiNezet();
        new MockKincsesLadaController(nezet);
        nezet.setVisible(true);
    }
}
