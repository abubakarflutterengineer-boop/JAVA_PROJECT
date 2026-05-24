package forms;

import javax.swing.*;
import java.awt.*;
import customComponents.customButton;
import customTables.CustomResultTable;
import service.ResultService;
import customAppMaterial.AppColors;
public class ResultForm extends JPanel {
    private final ResultService service;
    private final CustomResultTable table;
    private int selectedRollNo = -1;
    public ResultForm() {
        setLayout(new BorderLayout(10, 10));
        setBackground(AppColors.background);
        //table and service table goes from here
        table = new CustomResultTable();
        service = new ResultService(table);
        service.loadTableData();
        //fomr panel goes from here
        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        form.setBackground(AppColors.background);
        form.add(service.getRollNo());
        form.add(service.getName());
        form.add(service.getExamType());
        form.add(service.getDld());
        form.add(service.getIslamicStudy());
        form.add(service.getPom());
        form.add(service.getOop());
        form.add(service.getDatabaseSubject());
        form.add(service.getExpositoryWriting());
        form.add(service.getFehmUlQuran());
        //btton panel goes from here
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnPanel.setBackground(AppColors.background);
        customButton add = new customButton("ADD");
        customButton update = new customButton("UPDATE");
        customButton delete = new customButton("DELETE");
        btnPanel.add(add);
        btnPanel.add(update);
        btnPanel.add(delete);
        //table click event goes from here
        table.getTable()
                .getSelectionModel()
                .addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            int row = table.getTable().getSelectedRow();
            if (row == -1) return;
            try {
                selectedRollNo = Integer.parseInt(  table.getTable().getValueAt(row, 0).toString() );
                service.getRollNo().setText(table.getTable().getValueAt(row, 0).toString());
                service.getName().setText(table.getTable().getValueAt(row, 1).toString());
                service.getExamType().setText(table.getTable().getValueAt(row, 2).toString());
                service.getDld().setText(table.getTable().getValueAt(row, 3).toString());
                service.getIslamicStudy().setText(table.getTable().getValueAt(row, 4).toString());
                service.getPom().setText(table.getTable().getValueAt(row, 5).toString());
                service.getOop().setText(table.getTable().getValueAt(row, 6).toString());
                service.getDatabaseSubject().setText(table.getTable().getValueAt(row, 7).toString());
                service.getExpositoryWriting().setText(table.getTable().getValueAt(row, 8).toString());
                service.getFehmUlQuran().setText(table.getTable().getValueAt(row, 9).toString());
            } catch (Exception ex) {
                selectedRollNo = -1;
            }
        });
        //add button geos from here
        add.addActionListener(e -> {
            service.saveToDatabase();
            service.loadTableData();
        });
        //update button goes from here
        update.addActionListener(e -> {
            if (selectedRollNo == -1) return;
            service.updateResult();
            service.loadTableData();
        });
        //delete button goes from here
        delete.addActionListener(e -> {
            if (selectedRollNo == -1) return;
            service.deleteResult();
            service.loadTableData();
            selectedRollNo = -1;
        });
        //top panel goes from here
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(AppColors.background);
        top.add(form, BorderLayout.NORTH);
        top.add(btnPanel, BorderLayout.SOUTH);
        //mian layeout goes from here
        add(top, BorderLayout.NORTH);
        add(
                new JScrollPane(table.getTable()),
                BorderLayout.CENTER
        );
    }
}