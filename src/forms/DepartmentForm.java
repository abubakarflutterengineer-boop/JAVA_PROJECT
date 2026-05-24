package forms;

import javax.swing.*;
import java.awt.*;
import customComponents.customButton;
import customTables.CustomDepartmentTable;
import service.DepartmentService;
import customAppMaterial.AppColors;

public class DepartmentForm extends JPanel {
    private final DepartmentService service;
    private final CustomDepartmentTable table;
    private int selectedId = -1;

    public DepartmentForm() {
        //panel settings goes from here
        setLayout(new BorderLayout(15, 15));
        setBackground(AppColors.background);
        //table and service goes from here
        table = new CustomDepartmentTable();
        service = new DepartmentService(table);
        service.loadTableData();
        //form panel goes form here
        JPanel form = new JPanel(new GridLayout(5, 1, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        form.setBackground(AppColors.background);
        form.add(service.getId());
        form.add(service.getName());
        form.add(service.getHeadOfDepartment());
        form.add(service.getTotalTeachers());
        form.add(service.getTotalClasses());
        //button panel goes from here
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        btnPanel.setBackground(AppColors.background);
        customButton addBtn = new customButton("ADD");
        customButton updateBtn = new customButton("UPDATE");
        customButton deleteBtn = new customButton("DELETE");
        btnPanel.add(addBtn);
        btnPanel.add(updateBtn);
        btnPanel.add(deleteBtn);
        //table click evetn goes from here
        table.getTable().getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            int row = table.getTable().getSelectedRow();
            if (row == -1) return;
            selectedId = Integer.parseInt(table.getTable().getValueAt(row, 0).toString());
            service.getId().setText(table.getTable().getValueAt(row, 0).toString());
            service.getName().setText(table.getTable().getValueAt(row, 1).toString());
            service.getHeadOfDepartment().setText(table.getTable().getValueAt(row, 2).toString());
            service.getTotalTeachers().setText(table.getTable().getValueAt(row, 3).toString());
            service.getTotalClasses().setText(table.getTable().getValueAt(row, 4).toString());
        });
        //add button goes from here
        addBtn.addActionListener(e -> {
            service.saveToDatabase();
            service.loadTableData();
        });
        //update button goes from heere
        updateBtn.addActionListener(e -> {
            if (selectedId == -1) {
                return;
            }
            service.updateDepartment();
            service.loadTableData();
        });
        //delete button goes from here
        deleteBtn.addActionListener(e -> {
            if (selectedId == -1) {
                return;
            }
            service.deleteDepartment();
            service.loadTableData();
            selectedId = -1;
        });
        //top panel is here
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(AppColors.background);
        topPanel.add(form, BorderLayout.CENTER);
        topPanel.add(btnPanel, BorderLayout.SOUTH);
        //this is main panel
        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(table.getTable()), BorderLayout.CENTER);
    }
}