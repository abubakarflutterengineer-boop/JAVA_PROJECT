package customAppMaterial;

import javax.swing.*;
import java.awt.*;

public class DashedBoardCard extends JPanel {
    public DashedBoardCard(String imagePath,String titleText,String descText,Color bgColor) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(bgColor);
        setBorder(BorderFactory.createCompoundBorder(
  BorderFactory.createLineBorder(new Color(220, 220, 220), 1),BorderFactory.createEmptyBorder( 25,20, 25, 20 )));
        ImageIcon imageIcon = new ImageIcon(getClass().getResource(imagePath) );
        Image image = imageIcon.getImage();
        Image scaledImage = image.getScaledInstance(95,95, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(scaledImage));
        imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel title = new JLabel(titleText);
        title.setFont(AppFonts.BUTTON);
        title.setForeground(new Color(25, 45, 80));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        JTextArea desc = new JTextArea(descText);
        desc.setFont(AppFonts.SMALL);
        desc.setForeground( new Color(90, 90, 90));
        desc.setBackground(bgColor);
        desc.setLineWrap(true);
        desc.setWrapStyleWord(true);
        desc.setEditable(false);
        desc.setFocusable(false);
        desc.setOpaque(false);
        desc.setMaximumSize(new Dimension(220, 80) );
        desc.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(Box.createVerticalGlue());
        add(imageLabel);
        add(Box.createRigidArea( new Dimension(0, 18)));
        add(title);
        add(Box.createRigidArea(new Dimension(0, 12)));
        add(desc);
        add(Box.createVerticalGlue());
    }
}