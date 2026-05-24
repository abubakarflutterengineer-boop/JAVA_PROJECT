package service;

import customComponents.CustomTextField;
import customTables.CustomAdmissionTable;
import model.Admission;
import dao.AdmissionDAO;
import java.util.List;
import customAppMaterial.*;
public class AdmissionService {

    private final CustomTextField rollNo;
    private final CustomTextField name;
    private final CustomTextField fatherName;
    private final CustomTextField department;
    private final CustomTextField program;
    private final CustomTextField session;

    private final CustomAdmissionTable table;
    private final AdmissionDAO dao;
    //construcotr for this
    public AdmissionService(CustomAdmissionTable table) {
        this.table = table;
        this.dao = new AdmissionDAO();
        rollNo = createField("Enter your Roll No");
        name = createField("Enter your Name");
        fatherName = createField("Enter your Father Name");
        department = createField("Ente your Department");
        program = createField("Enter your Program");
        session = createField("Enter your Session");
    }
    private CustomTextField createField(String hint) {
        CustomTextField f = new CustomTextField(15);
        f.setPlaceHolder(hint);
        return f;
    }
    //getters
    public CustomTextField getRollNo() { return rollNo; }
    public CustomTextField getName() { return name; }
    public CustomTextField getFatherName() { return fatherName; }
    public CustomTextField getDepartment() { return department; }
    public CustomTextField getProgram() { return program; }
    public CustomTextField getSession() { return session; 
    }
    //rollNo input validation
    private Integer getValidRoll() {
        try {
            return Integer.parseInt(rollNo.getText().trim());
        } catch (NumberFormatException e) {
            DialogMessage.showWarning("Invalid rollNo! Please Enter valid rollNo.");
            return null;
        }
    }
    private Admission buildModel() {
        Integer roll = getValidRoll();
        if (roll == null) return null;
        Admission a = new Admission();
        a.setRollNo(roll);
        a.setName(name.getText().trim());
        a.setFatherName(fatherName.getText().trim());
        a.setDepartment(department.getText().trim());
        a.setProgram(program.getText().trim());
        a.setSession(session.getText().trim());
        return a;
    }
    //creation to save into the database
    public boolean saveToDatabase() {
        Admission a = buildModel();
        if (a == null) return false;
        dao.addStudent(a);
       DialogMessage.showSuccess("Sure you want to add?");
        clearFields();
        return true;
    }
    //show data of all the students
    public void loadTableData() {
        table.clearTable();
        List<Admission> list = dao.getAllStudents();
        for (Admission a : list) {
            table.addRow(new Object[]{
                    a.getRollNo(),
                    a.getName(),
                    a.getFatherName(),
                    a.getDepartment(),
                    a.getProgram(),
                    a.getSession()
            });
        }
    }
    //update data of students
    public boolean updateStudent() {
        Admission a = buildModel();
        if (a == null) return false;
        dao.updateStudent(a);
        DialogMessage.showSuccess("Sure you want to update data? ");
        clearFields();
        return true;
    }
    //delete data of student
    public boolean deleteStudent() {

        Integer roll = getValidRoll();
        if (roll == null) return false;

        dao.deleteStudent(roll);

       DialogMessage.showWarning("Do you want to delete data? In case of data lost it would not be recoverd.");
        clearFields();
        return true;
    }
    //clear text form fields after etnering the data
    private void clearFields() {

        rollNo.setText("");
        name.setText("");
        fatherName.setText("");
        department.setText("");
        program.setText("");
        session.setText("");
    }
}