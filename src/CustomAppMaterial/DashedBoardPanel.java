package customAppMaterial;

import javax.swing.*;
import java.awt.*;
public class DashedBoardPanel extends JPanel {

    public DashedBoardPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 248, 252));
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(new Color(245, 248, 252));
        ImageIcon imageIcon = new ImageIcon(getClass().getResource("/resources/icons/school.png"));
        Image image = imageIcon.getImage();
        Image scaledImage = image.getScaledInstance( 90,90,Image.SCALE_SMOOTH );
        JLabel icon = new JLabel(new ImageIcon(scaledImage));
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel title = new JLabel("University Management System");
        title.setFont(AppFonts.TITLE);
        title.setForeground(AppColors.universitytitle);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel subtitle = new JLabel("Smart Digital Solution For Educational Institutes");
        subtitle.setFont(AppFonts.BUTTON);
        subtitle.setForeground(AppColors.subTitle);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel desc1 = new JLabel("Manage Admissions, Results, Teachers, Classes & Departments");
        desc1.setFont(AppFonts.NORMAL);
        desc1.setForeground(Color.DARK_GRAY);
        desc1.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel desc2 = new JLabel("Designed To Simplify Daily University Operations Efficiently");
        desc2.setFont(AppFonts.SMALL);
        desc2.setForeground(Color.GRAY);
        desc2.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel hint = new JLabel("Select Any Menu From Above To Continue");
        hint.setFont(AppFonts.SMALL);
        hint.setForeground(new Color(22, 58, 110));
        hint.setAlignmentX(Component.CENTER_ALIGNMENT);
        JPanel cardsPanel = new JPanel(new GridLayout(1, 3, 25, 25));
        cardsPanel.setBackground(AppColors.panelBackground);
        cardsPanel.setBorder(BorderFactory.createEmptyBorder(30,70,40,70));
        cardsPanel.add(new DashedBoardCard(
                        "/resources/icons/student.png",
                        "Student Management",
                        "Handle Student Admissions, Results, Academic Records & Student Information Easily.",
                        new Color(225, 239, 255)));
        cardsPanel.add(new DashedBoardCard(
                        "/resources/icons/teacher.png",
                        "Teacher Management",
                        "Manage Teacher Profiles, Subjects, Contact Information & Teaching Records.",
                        new Color(229, 250, 239)));
        cardsPanel.add(new DashedBoardCard(
                        "/resources/icons/university.png",
                        "Institute Management",
                        "Organize Departments, Classes, Sessions & Institutional Activities Efficiently.",
                        new Color(255, 241, 224)));
        center.add(Box.createVerticalGlue());
        center.add(icon);
        center.add(Box.createRigidArea(new Dimension(0, 15)));
        center.add(title);
        center.add(Box.createRigidArea(new Dimension(0, 10)));
        center.add(subtitle);
        center.add(Box.createRigidArea(new Dimension(0, 15)));
        center.add(desc1);
        center.add(Box.createRigidArea(new Dimension(0, 8)));
        center.add(desc2);
        center.add(Box.createRigidArea(new Dimension(0, 20)));
        center.add(hint);
        center.add(Box.createRigidArea(new Dimension(0, 25)));
        center.add(cardsPanel);
        center.add(Box.createVerticalGlue());
        add(center, BorderLayout.CENTER);
    }
}