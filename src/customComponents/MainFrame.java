package customComponents;

import javax.swing.*;
import java.awt.*;
import forms.*;
import customAppMaterial.*;
public class MainFrame extends JFrame {
    private final JPanel contentPanel;
    public MainFrame() {
        //frame setting is here
        setTitle("University System");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        //navigation bar is here
        JPanel navBar = new JPanel(new FlowLayout(FlowLayout.LEFT,25,10));
        navBar.setBackground(new Color(245, 245, 245));
        Font menuFont = AppFonts.SMALL;
        //buttons are here
        JButton studentBtn = new JButton("Student");
        JButton teacherBtn = new JButton("Teacher");
        JButton instituteBtn = new JButton("Institute");
        styleMenuButton(studentBtn, menuFont);
        styleMenuButton(teacherBtn, menuFont);
        styleMenuButton(instituteBtn, menuFont);
        navBar.add(studentBtn);
        navBar.add(teacherBtn);
        navBar.add(instituteBtn);
        add(navBar, BorderLayout.NORTH);
        //content panel is here
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(AppColors.background);
        contentPanel.add(new DashedBoardPanel(), BorderLayout.CENTER);
        add(contentPanel, BorderLayout.CENTER);
        //forms are here
        AdmissionForm admissionForm = new AdmissionForm();
        ResultForm resultForm = new ResultForm();
        TeacherForm teacherForm = new TeacherForm();
        DepartmentForm departmentForm = new DepartmentForm();
        ClassForm classForm = new ClassForm();
        //student menu is here
        JPopupMenu studentMenu = new JPopupMenu();
        JMenuItem admissionItem = new JMenuItem("Admission");
        JMenuItem resultItem = new JMenuItem("Result");
        studentMenu.add(admissionItem);
        studentMenu.add(resultItem);
        //institute menu is here
        JPopupMenu instituteMenu = new JPopupMenu();
        JMenuItem departmentItem = new JMenuItem("Department");
        JMenuItem classItem = new JMenuItem("Class");
        instituteMenu.add(departmentItem);
        instituteMenu.add(classItem);
        //button actions are here
        studentBtn.addActionListener(e -> studentMenu.show( studentBtn,0,studentBtn.getHeight()));
        instituteBtn.addActionListener(e ->instituteMenu.show(instituteBtn,0,instituteBtn.getHeight()));
        teacherBtn.addActionListener(e ->showPanel(teacherForm));
        //menu actions are here
        admissionItem.addActionListener(e -> showPanel(admissionForm));
        resultItem.addActionListener(e ->showPanel(resultForm));
        departmentItem.addActionListener(e ->showPanel(departmentForm));
        classItem.addActionListener(e ->showPanel(classForm));
        setVisible(true);
    }
    //show panel method is here
    private void showPanel(JPanel panel) {
        contentPanel.removeAll();
        contentPanel.add(panel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }
    //button styles are here
    private void styleMenuButton(
            JButton btn,
            Font font
    ) {
        btn.setFont(font);
        btn.setForeground(new Color(50, 50, 50));
        btn.setBackground(AppColors.textFieldBackground);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8,15,8,15));
        btn.setCursor( new Cursor(Cursor.HAND_CURSOR));
        //menu bar hower effect is here
        btn.addMouseListener(
                new java.awt.event.MouseAdapter() {
                    @Override
                    public void mouseEntered( java.awt.event.MouseEvent evt) {
                        btn.setBackground(AppColors.darkgreenHeader);
                        btn.setForeground(AppColors.textFieldBackground);}
                    @Override
                    public void mouseExited(
                            java.awt.event.MouseEvent evt
                    ) { btn.setBackground(AppColors.textFieldBackground);
                        btn.setForeground(
                                new Color(50, 50, 50)
                        );
                    }
                }
        );
    }
}