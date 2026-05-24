package service;

import customComponents.CustomTextField;
import customTables.CustomClassTable;
import model.Classes;
import dao.ClassesDAO;
import java.util.List;
import customAppMaterial.DialogMessage;
public class ClassService {
    private final CustomTextField id;
    private final CustomTextField className;
    private final CustomTextField department;
    private final CustomTextField semester;
    private final CustomTextField section;
    private final CustomTextField totalStudents;
    private final CustomClassTable table;
    private final ClassesDAO dao;
    public ClassService(CustomClassTable table) {
        this.table = table;
        this.dao = new ClassesDAO();
        id = createField("Enter Class ID");
        className = createField("Enter Class Name");
        department = createField("Enter Department");
        semester = createField("Enter Semester (int)");
        section = createField("Enter Section");
        totalStudents = createField("Enter Total Students (int)");
    }
    private CustomTextField createField(String hint) {
        CustomTextField f = new CustomTextField(15);
        f.setPlaceHolder(hint);
        return f;
    }
    public CustomTextField getId() { return id; }
    public CustomTextField getClassName() { return className; }
    public CustomTextField getDepartment() { return department; }
    public CustomTextField getSemester() { return semester; }
    public CustomTextField getSection() { return section; }
    public CustomTextField getTotalStudents() { return totalStudents; }
    //modle is here
    private Classes buildModel(boolean requireId) {
        Integer Id = null;
        if (requireId) {
            try {
                Id = Integer.parseInt(id.getText().trim());
            } catch (Exception e) {
                DialogMessage.showWarning("Invalid ID");
                return null;
            }
        }
        try {
            Classes c = new Classes();
            if (requireId) c.setId(Id);
            c.setClassName(className.getText().trim());
            c.setDepartment(department.getText().trim());
            c.setSemester(Integer.parseInt(semester.getText().trim()));
            c.setSection(section.getText().trim());
            c.setTotalStudents(Integer.parseInt(totalStudents.getText().trim()));
            return c;

        } catch (Exception e) {
            DialogMessage.showWarning("Please enter valid values");
            return null;
        }
    }
    //add goes from here
    public boolean saveToDatabase() {
        Classes c = buildModel(false);
        if (c == null) return false;
        dao.addClass(c);
        DialogMessage.showSuccess("Class Data Added  Successfully!");
        clearFields();
        loadTableData();
        return true;
    }
    //load data into table
    public void loadTableData() {
        table.clearTable();
        List<Classes> list = dao.getAllClasses();
        for (Classes c : list) {
            table.addRow(new Object[]{
                    c.getId(),
                    c.getClassName(),
                    c.getDepartment(),
                    c.getSemester(),
                    c.getSection(),
                    c.getTotalStudents()
            });
        }
    }
    //update data goes from here
    public boolean updateClasses() {
        Classes c = buildModel(true);
        if (c == null) return false;
        dao.updateClasses(c);
        DialogMessage.showSuccess("Class Data Updated Successfully!");
        clearFields();
        loadTableData();
        return true;
    }
    //delete data goes from here
    public boolean deleteClasses(int idValue) { 
        try {
            dao.deleteClasses(idValue);

            DialogMessage.showWarning("Class Data Deleted Successfully!");
            clearFields();
            loadTableData();
            return true;

        } catch (Exception e) {
            DialogMessage.showWarning("Delete failed");
            return false;
        }
    }
    //clear fields after adding the data
    private void clearFields() {
        id.setText("");
        className.setText("");
        department.setText("");
        semester.setText("");
        section.setText("");
        totalStudents.setText("");
    }
}