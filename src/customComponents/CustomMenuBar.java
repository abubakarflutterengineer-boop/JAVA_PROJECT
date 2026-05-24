package customComponents;

import javax.swing.*;
import java.awt.*;
import customAppMaterial.*;

public class CustomMenuBar extends JPanel {

    public CustomMenuBar() {
        //custom menu bar setting
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(1000, 60));
        setBackground(AppColors.success);
        //menu titile
        JLabel title = new JLabel("University Management System");
        title.setForeground(Color.WHITE);
        title.setFont(AppFonts.HEADING);
        title.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));
        //right panel
        JPanel rightPanel =new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        rightPanel.setOpaque(false);
       //custom buttons
        
//adding components
        add(title, BorderLayout.WEST);

        add(rightPanel, BorderLayout.EAST);
    }
}