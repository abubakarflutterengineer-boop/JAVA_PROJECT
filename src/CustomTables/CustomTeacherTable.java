package customTables;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import customAppMaterial.*;

public class CustomTeacherTable extends JPanel {

    private final JTable table;
    private final DefaultTableModel model;
    public JTable getTable() {
    return table;
}
    public CustomTeacherTable() {
        setLayout(new BorderLayout());
        //columns of table
        String[] columns = {
                "ID",
                "Name",
                "Department",
                "Subject",
                "Phone Number",
                "Email",
                "Qualification",
                "Experience"
        };
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        //talbe style
        table.setRowHeight(30);
        table.setFont(AppFonts.SMALL);
        table.getTableHeader().setFont(AppFonts.NORMAL);
        table.getTableHeader().setBackground(AppColors.darkgreenHeader);
        table.getTableHeader().setForeground(AppColors.textFieldBackground);
        table.setSelectionBackground(AppColors.background);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
    }
    //method to addd the row
    public void addRow(Object[] row) {
        model.addRow(row);
    }
    //method to clear table
    public void clearTable() {
        model.setRowCount(0);
    }

    
}