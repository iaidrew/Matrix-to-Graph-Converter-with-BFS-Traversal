package main;

import gui.MatrixGraphGUI;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new MatrixGraphGUI().setVisible(true);
        });
    }
}
