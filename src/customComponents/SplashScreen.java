package customComponents;

import javax.swing.*;
import java.awt.*;
import customAppMaterial.*;

public class SplashScreen extends JWindow {

    public SplashScreen() {
        //this is window size
        setSize(700, 500);
        setLocationRelativeTo(null);
        //this is main panel
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(AppColors.primary);
        //center panel goes from here
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(new Color(245, 248, 250));
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        //logo goes from here
        ImageIcon imageIcon = new ImageIcon(
        getClass().getResource("/resources/icons/splash.png"));
        Image image = imageIcon.getImage();
        Image scaledImage = image.getScaledInstance(100,100,Image.SCALE_SMOOTH);
        JLabel icon = new JLabel(new ImageIcon(scaledImage));
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);
        //title goes from here
        JLabel title = new JLabel("University Management System");
        title.setFont(AppFonts.TITLE);
        title.setForeground(AppColors.darkgreenHeader);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        //sub title goes from here
        JLabel subtitle = new JLabel("Manage Students, Teachers & Institute Efficiently");
        subtitle.setFont(AppFonts.BUTTON);
        subtitle.setForeground(Color.DARK_GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        //loading text goes from here
        JLabel loading = new JLabel("Loading Application...");
        loading.setFont(AppFonts.SMALL);
        loading.setForeground(AppColors.textFieldBorder);
        loading.setAlignmentX(Component.CENTER_ALIGNMENT);
        //progress bar goes from here
        JProgressBar progressBar = new JProgressBar();
        progressBar.setMinimum(0);
        progressBar.setMaximum(100);
        progressBar.setValue(0);
        progressBar.setStringPainted(true);
        progressBar.setForeground(AppColors.darkgreenHeader);
        progressBar.setBackground(AppColors.textFieldBackground);
        //add panel  goes from here
        centerPanel.add(Box.createVerticalGlue());
        centerPanel.add(icon);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        centerPanel.add(title);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        centerPanel.add(subtitle);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 25)));
        centerPanel.add(loading);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        centerPanel.add(progressBar);
        centerPanel.add(Box.createVerticalGlue());
        panel.add(centerPanel, BorderLayout.CENTER);
        add(panel);
        //show splash here 
        setVisible(true);
        //loading animation goes from her
        try {
            for (int i = 0; i <= 100; i++) {
                Thread.sleep(100);
                progressBar.setValue(i);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        //close splash after creation this.
        dispose();
        //open main frame after splash screen
        SwingUtilities.invokeLater(() -> new MainFrame());
    }
}