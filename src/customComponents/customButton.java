package customComponents;

import javax.swing.*;
import java.awt.*;
import customAppMaterial.*;

public class customButton extends JButton {

    public customButton(String text) {

        super(text);
        // button styling
        setText(text);
        setFocusPainted(false);
        setBackground(AppColors.success);
        setForeground(AppColors.textFieldBackground);
        setFont(AppFonts.BUTTON);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        // Rounded padding effect
        setMargin(new Insets(10, 20, 10, 20));
        // Remove ugly border
        setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    }
}