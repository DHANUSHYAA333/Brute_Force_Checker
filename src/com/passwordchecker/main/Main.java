
package com.passwordchecker.main;

import com.passwordchecker.gui.PasswordGUI;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            PasswordGUI gui = new PasswordGUI();
            gui.setVisible(true);
        });

    }
}
