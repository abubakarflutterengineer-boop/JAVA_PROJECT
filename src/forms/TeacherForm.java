package forms;

import javax.swing.*;
import java.awt.*;
import customComponents.customButton;
import customTables.CustomTeacherTable;
import service.TeacherService;
import customAppMaterial.AppColors;

public class TeacherForm extends JPanel {

    private final TeacherService service;
    private final CustomTeacherTable table;
    private int selectedId = -1;
    public TeacherForm() {
        setLayout(new BorderLayout(15, 15));
        setBackground(AppColors.background);
        //table + service
        table = new CustomTeacherTable();
        service = new TeacherService(table);
        service.loadTableData();
//form panel
        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        form.setBackground(AppColors.background);
        form.add(service.getId());
        form.add(service.getName());
        form.add(service.getDepartment());
        form.add(service.getSubject());
        form.add(service.getPhoneNumber());
        form.add(service.getEmail());
        form.add(service.getQualification());
        form.add(service.getExperience());
        //button panel here
        JPanel btnPanel = new JPanel(new FlowLayout());
        btnPanel.setBackground(AppColors.background);
        customButton add = new customButton("ADD");
        customButton update = new customButton("UPDATE");
        customButton delete = new customButton("DELETE");
        add.setPreferredSize(new Dimension(120, 35));
        update.setPreferredSize(new Dimension(120, 35));
        delete.setPreferredSize(new Dimension(120, 35));
        btnPanel.add(add);
        btnPanel.add(update);
        btnPanel.add(delete);
        //table click event
        table.getTable().getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            int r = table.getTable().getSelectedRow();
            if (r == -1) return;
            selectedId = Integer.parseInt(table.getTable().getValueAt(r, 0).toString());
            service.getId().setText(table.getTable().getValueAt(r, 0).toString());
            service.getName().setText(table.getTable().getValueAt(r, 1).toString());
            service.getDepartment().setText(table.getTable().getValueAt(r, 2).toString());
            service.getSubject().setText(table.getTable().getValueAt(r, 3).toString());
            service.getPhoneNumber().setText(table.getTable().getValueAt(r, 4).toString());
            service.getEmail().setText(table.getTable().getValueAt(r, 5).toString());
            service.getQualification().setText(table.getTable().getValueAt(r, 6).toString());
            service.getExperience().setText(table.getTable().getValueAt(r, 7).toString());
        });
//button actions
        add.addActionListener(e -> {
            service.saveToDatabase();
            service.loadTableData();
        });

        update.addActionListener(e -> {
            if (selectedId == -1) {
                JOptionPane.showMessageDialog(null, "Please select teacher first.");
                return;
            }
            service.updateTeacher();
            service.loadTableData();
        });
        delete.addActionListener(e -> {

            if (selectedId == -1) {
                JOptionPane.showMessageDialog(null, "Please select teacher first.");
                return;
            }
            service.deleteTeacher();
            service.loadTableData();
        });
        //addint to main layout
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(AppColors.background);
        topPanel.add(form, BorderLayout.NORTH);
        topPanel.add(btnPanel, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(table.getTable()), BorderLayout.CENTER);
    }
}