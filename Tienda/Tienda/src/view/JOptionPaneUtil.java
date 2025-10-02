package view;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

/** Helper de diálogos. */
public final class JOptionPaneUtil {
    private JOptionPaneUtil() {}
    public static void error(JFrame parent, String msg) { JOptionPane.showMessageDialog(parent, msg, "Error", JOptionPane.ERROR_MESSAGE); }
    public static void info(JFrame parent, String msg) { JOptionPane.showMessageDialog(parent, msg, "Info", JOptionPane.INFORMATION_MESSAGE); }
}
