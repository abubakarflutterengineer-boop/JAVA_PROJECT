package service;

import customComponents.CustomTextField;
import customTables.CustomTeacherTable;
import model.Teacher;
import dao.TeacherDAO;
import java.util.List;
import customAppMaterial.*;

public class TeacherService {

    // =========================
    // FIELDS
    // =========================
    private final CustomTextField id;
    private final CustomTextField name;
    private final CustomTextField department;
    private final CustomTextField subject;
    private final CustomTextField phoneNumber;
    private final CustomTextField email;
    private final CustomTextField qualification;
    private final CustomTextField experience;

    // =========================
    // TABLE + DAO
    // =========================
    private final CustomTeacherTable table;
    private final TeacherDAO dao;

    // =========================
    // CONSTRUCTOR
    // =========================
    public TeacherService(CustomTeacherTable table) {

        this.table = table;

        this.dao = new TeacherDAO();

        id = createField("Enter Teacher ID");

        name = createField("Enter Teacher Name");

        department = createField("Enter Teacher Department");

        subject = createField("Enter Teacher Subject");

        phoneNumber = createField("Enter Teacher Phone Number");

        email = createField("Enter Teacher Email");

        qualification = createField("Enter Teacher Qualification");

        experience = createField("Enter Teacher Experience");
    }

    // =========================
    // CREATE FIELD
    // =========================
    private CustomTextField createField(String hint) {

        CustomTextField f = new CustomTextField(15);

        f.setPlaceHolder(hint);

        return f;
    }

    // =========================
    // GETTERS
    // =========================
    public CustomTextField getId() {
        return id;
    }

    public CustomTextField getName() {
        return name;
    }

    public CustomTextField getDepartment() {
        return department;
    }

    public CustomTextField getSubject() {
        return subject;
    }

    public CustomTextField getPhoneNumber() {
        return phoneNumber;
    }

    public CustomTextField getEmail() {
        return email;
    }

    public CustomTextField getQualification() {
        return qualification;
    }

    public CustomTextField getExperience() {
        return experience;
    }

    // =========================
    // VALIDATE ID
    // =========================
    private Integer getValidId() {

        try {

            return Integer.parseInt(id.getText().trim());

        } catch (Exception e) {

            DialogMessage.showWarning(
                    "Invalid ID! Please enter valid ID."
            );

            return null;
        }
    }

    // =========================
    // BUILD MODEL
    // =========================
    private Teacher buildModel() {

        Integer teacherId = getValidId();

        if (teacherId == null) {
            return null;
        }

        Teacher t = new Teacher();

        t.setId(teacherId);

        t.setName(name.getText().trim());

        t.setDepartment(department.getText().trim());

        t.setSubject(subject.getText().trim());

        t.setPhoneNumber(phoneNumber.getText().trim());

        t.setEmail(email.getText().trim());

        t.setQualification(qualification.getText().trim());

        t.setExperience(experience.getText().trim());

        return t;
    }

    // =========================
    // SAVE DATA
    // =========================
    public boolean saveToDatabase() {

        Teacher t = buildModel();

        if (t == null) {
            return false;
        }

        dao.addTeacher(t);

        DialogMessage.showSuccess(
                "Teacher Added Successfully!"
        );

        clearFields();

        loadTableData();

        return true;
    }

    // =========================
    // LOAD TABLE DATA
    // =========================
    public void loadTableData() {

        table.clearTable();

        List<Teacher> list = dao.getAllTeachers();

        for (Teacher t : list) {

            table.addRow(new Object[]{

                    t.getId(),

                    t.getName(),

                    t.getDepartment(),

                    t.getSubject(),

                    t.getPhoneNumber(),

                    t.getEmail(),

                    t.getQualification(),

                    t.getExperience()
            });
        }
    }

    // =========================
    // UPDATE DATA
    // =========================
    public boolean updateTeacher() {

        Teacher t = buildModel();

        if (t == null) {
            return false;
        }

        dao.updateTeacher(t);

        DialogMessage.showSuccess(
                "Teacher Updated Successfully!"
        );

        clearFields();

        loadTableData();

        return true;
    }

    // =========================
    // DELETE DATA
    // =========================
    public boolean deleteTeacher() {

        Integer teacherId = getValidId();

        if (teacherId == null) {
            return false;
        }

        dao.deleteTeacher(teacherId);

        DialogMessage.showWarning(
                "Teacher Deleted Successfully!"
        );

        clearFields();

        loadTableData();

        return true;
    }

    // =========================
    // CLEAR FIELDS
    // =========================
    private void clearFields() {

        id.setText("");

        name.setText("");

        department.setText("");

        subject.setText("");

        phoneNumber.setText("");

        email.setText("");

        qualification.setText("");

        experience.setText("");
    }
}