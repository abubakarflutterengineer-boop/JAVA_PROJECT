package forms;

import javax.swing.*;
import java.awt.*;
import customComponents.customButton;
import customTables.CustomAdmissionTable;
import service.AdmissionService;
import customAppMaterial.AppColors;
public class AdmissionForm extends JPanel {
    private final AdmissionService service;
    private final CustomAdmissionTable table;
    private int selectedRoll = -1;
    public AdmissionForm() {
        setLayout(new BorderLayout(15, 15));
        setBackground(AppColors.background);
        //table  and service are here
        table = new CustomAdmissionTable();
        service = new AdmissionService(table);
        service.loadTableData();
        //form UI
        JPanel form = new JPanel(new GridLayout(3, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        form.setBackground(AppColors.background);
        form.add(service.getRollNo());
        form.add(service.getName());
        form.add(service.getFatherName());
        form.add(service.getDepartment());
        form.add(service.getProgram());
        form.add(service.getSession());
        //buttons panel
        JPanel btnPanel = new JPanel(new FlowLayout());
        btnPanel.setBackground(AppColors.background);
        customButton add = new customButton("ADD");
        customButton update = new customButton("UPDATE");
        customButton delete = new customButton("DELETE");
        btnPanel.add(add);
        btnPanel.add(update);
        btnPanel.add(delete);
        //table clikck events
        table.getTable().getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            int r = table.getTable().getSelectedRow();
            if (r == -1) return;
            selectedRoll = Integer.parseInt(
                    table.getTable().getValueAt(r, 0).toString()
            );
            service.getRollNo().setText(table.getTable().getValueAt(r, 0).toString());
            service.getName().setText(table.getTable().getValueAt(r, 1).toString());
            service.getFatherName().setText(table.getTable().getValueAt(r, 2).toString());
            service.getDepartment().setText(table.getTable().getValueAt(r, 3).toString());
            service.getProgram().setText(table.getTable().getValueAt(r, 4).toString());
            service.getSession().setText(table.getTable().getValueAt(r, 5).toString());
        });
        //buttons action funcitons
        add.addActionListener(e -> {
            service.saveToDatabase();
            service.loadTableData();
        });
        update.addActionListener(e -> {
            if (selectedRoll == -1) return;
            service.updateStudent();
            service.loadTableData();
        });
        delete.addActionListener(e -> {
            if (selectedRoll == -1) return;
            service.deleteStudent();
            service.loadTableData();
        });
        //adding  to main panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(AppColors.background);
        topPanel.add(form, BorderLayout.NORTH);
        topPanel.add(btnPanel, BorderLayout.SOUTH);
        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(table.getTable()), BorderLayout.CENTER);
    }
}