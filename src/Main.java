import ui.DonorGUI;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            DonorGUI gui = new DonorGUI();
            gui.setVisible(true);
        });
    }
}
