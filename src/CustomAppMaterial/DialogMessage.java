package customAppMaterial;

import javax.swing.*;

public class DialogMessage {

    public static void showError(String message) {

        UIManager.put("OptionPane.messageFont", AppFonts.SMALL);
        UIManager.put("OptionPane.buttonFont", AppFonts.SMALL);

        JOptionPane.showMessageDialog(
                null,
                message,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }

    public static void showSuccess(String message) {

        UIManager.put("OptionPane.messageFont", AppFonts.SMALL);

        JOptionPane.showMessageDialog(
                null,
                message,
                "Success",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void showWarning(String message) {

        JOptionPane.showMessageDialog(
                null,
                message,
                "Warning",
                JOptionPane.WARNING_MESSAGE
        );
    }
}