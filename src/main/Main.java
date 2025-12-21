package main;

import gui.MainWindow;
import db.DBConnection;

public class Main {
    public static void main(String[] args) {
        try {
            DBConnection.initializeDatabase();
            javax.swing.SwingUtilities.invokeLater(() -> {
                MainWindow mw = new MainWindow();
                mw.setVisible(true);
            });
        } catch (Exception e) {
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(null, "Fatal error: " + e.getMessage());
        }
    }
}
