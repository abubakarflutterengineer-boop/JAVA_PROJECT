package service;

import customComponents.CustomTextField;
import customTables.CustomDepartmentTable;
import model.Department;
import dao.DepartmentDAO;
import java.util.List;
import customAppMaterial.DialogMessage;

public class DepartmentService {
    private final CustomTextField id;
    private final CustomTextField name;
    private final CustomTextField headOfDepartment;
    private final CustomTextField totalTeachers;
    private final CustomTextField totalClasses;
    private final CustomDepartmentTable table;
    private final DepartmentDAO dao;

    public DepartmentService(CustomDepartmentTable table) {

        this.table = table;
        this.dao = new DepartmentDAO();
        id = createField("Enter Department ID");
        name = createField("Enter Department Name");
        headOfDepartment = createField("Enter Head Of Department");
        totalTeachers = createField("Enter total number of teachers");
        totalClasses = createField("Enter total number of classes");
    }
    private CustomTextField createField(String hint) {
        CustomTextField f = new CustomTextField(15);
        f.setPlaceHolder(hint);
        return f;
    }
    public CustomTextField getId() { return id; }
    public CustomTextField getName() { return name; }
    public CustomTextField getHeadOfDepartment() { return headOfDepartment; }
    public CustomTextField getTotalTeachers() { return totalTeachers; }
    public CustomTextField getTotalClasses() { return totalClasses; }
    private Integer getValidId() {
        try {
            return Integer.parseInt(id.getText().trim());
        } catch (Exception e) {
            DialogMessage.showWarning("Invalid ID!");
            return null;
        }
    }
    //validation field
    private Department buildModel(boolean requireId) {
        Integer Id = null;
        if (requireId) {
            Id = getValidId();
            if (Id == null) return null;
        }
        String nameVal = name.getText().trim();
        String hodVal = headOfDepartment.getText().trim();
        String totalTeachersVal = totalTeachers.getText().trim();
        String totalClassesVal = totalClasses.getText().trim();
        //validation goes from here
        if (nameVal.isEmpty() || hodVal.isEmpty()
                || totalTeachersVal.isEmpty()
                || totalClassesVal.isEmpty()) {
            DialogMessage.showWarning("All fields are required!");
            return null;
        }
        Department d = new Department();
        try {
            if (requireId) d.setId(Id);
            d.setName(nameVal);
            d.setHeadOfDepartment(hodVal);
            d.setTotalTeachers(Integer.parseInt(totalTeachersVal));
            d.setTotalClasses(Integer.parseInt(totalClassesVal));
        } catch (NumberFormatException e) {
            DialogMessage.showWarning("Enter valid numeric values!");
            return null;
        }

        return d;
    }
    //add data goes from here
    public boolean saveToDatabase() {
        Department d = buildModel(false);
        if (d == null) return false;
        dao.addDepartment(d);
        DialogMessage.showSuccess("Department Added Successfully!");
        clearFields();
        loadTableData();
        return true;
    }
    //load data into the table
    public void loadTableData() {
        table.clearTable();
        List<Department> list = dao.getAllDepartments();
        for (Department d : list) {
            table.addRow(new Object[]{
                    d.getId(),
                    d.getName(),
                    d.getHeadOfDepartment(),
                    d.getTotalTeachers(),
                    d.getTotalClasses()
            });
        }
    }
    //update data from here
    public boolean updateDepartment() {
        Department d = buildModel(true);
        if (d == null) return false;
        dao.updateDepartment(d);
        DialogMessage.showSuccess("Department Updated Successfully!");
        clearFields();
        loadTableData();
        return true;
    }
    //dlete department from here
    public boolean deleteDepartment() {
        Integer departmentId = getValidId();
        if (departmentId == null) return false;
        dao.deleteDepartment(departmentId);
        DialogMessage.showWarning("Department Deleted Successfully!");
        clearFields();
        loadTableData();
        return true;
    }
    //clear fields after adding data into table
    private void clearFields() {
        id.setText("");
        name.setText("");
        headOfDepartment.setText("");
        totalTeachers.setText("");
        totalClasses.setText("");
    }
}