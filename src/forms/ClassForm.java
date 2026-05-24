package forms;

import javax.swing.*;
import java.awt.*;

import customComponents.customButton;
import customTables.CustomClassTable;
import service.ClassService;
import customAppMaterial.AppColors;

public class ClassForm extends JPanel {

    private final ClassService service;
    private final CustomClassTable table;

    private int selectedId = -1;

    public ClassForm() {

        setLayout(new BorderLayout(10, 10));
        setBackground(AppColors.background);
        //service and table goes from here
        table = new CustomClassTable();
        service = new ClassService(table);
        service.loadTableData();
        //form goes from here
        JPanel form = new JPanel(new GridLayout(3, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        form.setBackground(AppColors.background);
        form.add(service.getId());
        form.add(service.getClassName());
        form.add(service.getDepartment());
        form.add(service.getSemester());
        form.add(service.getSection());
        form.add(service.getTotalStudents());
        //button panel goes from here
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnPanel.setBackground(AppColors.background);
        customButton add = new customButton("ADD");
        customButton update = new customButton("UPDATE");
        customButton delete = new customButton("DELETE");
        btnPanel.add(add);
        btnPanel.add(update);
        btnPanel.add(delete);
        //table click event goes from here
        table.getTable().getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            int row = table.getTable().getSelectedRow();
            if (row == -1) return;
            try {
                selectedId = Integer.parseInt(
                        table.getTable().getValueAt(row, 0).toString()
                );
                service.getId().setText(table.getTable().getValueAt(row, 0).toString());
                service.getClassName().setText(table.getTable().getValueAt(row, 1).toString());
                service.getDepartment().setText(table.getTable().getValueAt(row, 2).toString());
                service.getSemester().setText(table.getTable().getValueAt(row, 3).toString());
                service.getSection().setText(table.getTable().getValueAt(row, 4).toString());
                service.getTotalStudents().setText(table.getTable().getValueAt(row, 5).toString());

            } catch (Exception ex) {
                selectedId = -1;
            }
        });
        //add button goes from here
        add.addActionListener(e -> {
            service.saveToDatabase();
            service.loadTableData();
        });
        //update btton goes from here
        update.addActionListener(e -> {
            if (selectedId == -1) return;
            service.updateClasses();
            service.loadTableData();
        });
        //delete button goes from here
        delete.addActionListener(e -> {
            if (selectedId == -1) return;
            service.deleteClasses(selectedId);
            service.loadTableData();
            selectedId = -1;
        });
        //this is layout
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(AppColors.background);
        top.add(form, BorderLayout.NORTH);
        top.add(btnPanel, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table.getTable()), BorderLayout.CENTER);
    }
}