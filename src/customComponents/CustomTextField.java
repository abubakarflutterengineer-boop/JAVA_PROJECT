package customComponents;

import javax.swing.*;
import java.awt.*;
import customAppMaterial.AppColors;
import customAppMaterial.AppFonts;
public class CustomTextField extends JTextField {

    private String placeholder;

    public CustomTextField(int columns) {
        super(columns);
        setFont(AppFonts.SMALL);
        setBackground(AppColors.textFieldBackground);
        setForeground(AppColors.textFieldForeground);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(AppColors.textFieldBackground),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
    }

    public void setPlaceHolder(String text) {
        this.placeholder = text;
        repaint();
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (getText().isEmpty() && placeholder != null) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setColor(AppColors.textFieldBorder);
            g2.drawString(placeholder, 10, getHeight() / 2 + 5);
        }
    }
}