package customTables;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import customAppMaterial.*;
public class CustomResultTable extends JPanel {
    private final JTable table;
    private final DefaultTableModel model;
    public JTable getTable() {
        return table;
    }
    public CustomResultTable() {
        setLayout(new BorderLayout());
        String[] columns = {
                "Roll No",
                "Name",
                "Exam Type",
                "DLD",
                "Islamic Study",
                "POM",
                "OOP",
                "Database",
                "Expository Writing",
                "Fehm Ul Quran",
                "Percentage",
                "Grade"
        };

        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(AppFonts.SMALL);
        table.getTableHeader().setFont(AppFonts.NORMAL);
        table.getTableHeader().setBackground(AppColors.darkgreenHeader);
        table.getTableHeader().setForeground(AppColors.textFieldBackground);
        table.setSelectionBackground(AppColors.background);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
    }

    public void addRow(Object[] row) {
        model.addRow(row);
    }

    public void clearTable() {
        model.setRowCount(0);
    }
}