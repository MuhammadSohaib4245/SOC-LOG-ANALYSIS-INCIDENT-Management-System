package com.soc;

import com.soc.gui.DashboardFrame;
import javax.swing.SwingUtilities;

public class Main {
    public static void main() {
        SwingUtilities.invokeLater(() -> {
            DashboardFrame frame = new DashboardFrame();
            frame.setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
            frame.setVisible(true);
        });
    }
}