package service;

import customComponents.CustomTextField;
import customTables.CustomResultTable;
import model.Result;
import dao.ResultDAO;
import java.util.List;
import customAppMaterial.DialogMessage;

public class ResultService {
    private final CustomTextField rollNo;
    private final CustomTextField name;
    private final CustomTextField examType;
    private final CustomTextField dld;
    private final CustomTextField islamicStudy;
    private final CustomTextField pom;
    private final CustomTextField oop;
    private final CustomTextField databaseSubject;
    private final CustomTextField expositoryWriting;
    private final CustomTextField fehmUlQuran;
    private final CustomResultTable table;
    private final ResultDAO dao;
    private final ResultCalculator calculator;

    public ResultService(CustomResultTable table) {
        this.table = table;
        this.dao = new ResultDAO();
        this.calculator = new ResultCalculator();
        rollNo = createField("Enter Roll No");
        name = createField("Enter Your Name");
        examType = createField("Enter Exam Type (Mid/Final)");
        dld = createField("Enter Marks of Digital Logic Design");
        islamicStudy = createField("Enter Marks of Islamic Study");
        pom = createField("Enter Marks of Principle of Management");
        oop = createField("Enter Marks of Object Oriented Programming");
        databaseSubject = createField("Enter Marks of Data base subject");
        expositoryWriting = createField("Enter Marks of Expository Writing");
        fehmUlQuran = createField("Enter Marks of Fehm Ul Quran");
    }
    private CustomTextField createField(String hint) {
        CustomTextField f = new CustomTextField(15);
        f.setPlaceHolder(hint);
        return f;
    }
    // GETTERS
    public CustomTextField getRollNo() { return rollNo; }
    public CustomTextField getName() { return name; }
    public CustomTextField getExamType() { return examType; }
    public CustomTextField getDld() { return dld; }
    public CustomTextField getIslamicStudy() { return islamicStudy; }
    public CustomTextField getPom() { return pom; }
    public CustomTextField getOop() { return oop; }
    public CustomTextField getDatabaseSubject() { return databaseSubject; }
    public CustomTextField getExpositoryWriting() { return expositoryWriting; }
    public CustomTextField getFehmUlQuran() { return fehmUlQuran; }
    // BUILD MODEL
    private Result buildModel() {
        try {
            Result r = new Result();
            r.setRollNo(Integer.parseInt(rollNo.getText().trim()));
            r.setName(name.getText().trim());
            r.setExamType(examType.getText().trim());
            r.setDigitalLogicDesign(Double.parseDouble(dld.getText().trim()));
            r.setIslamicStudy(Double.parseDouble(islamicStudy.getText().trim()));
            r.setPrincipleOfManagement(Double.parseDouble(pom.getText().trim()));
            r.setObjectOrientedProgramming(Double.parseDouble(oop.getText().trim()));
            r.setDatabaseSubject(Double.parseDouble(databaseSubject.getText().trim()));
            r.setExpositoryWriting(Double.parseDouble(expositoryWriting.getText().trim()));
            r.setFehmUlQuran(Double.parseDouble(fehmUlQuran.getText().trim()));
            return r;

        } catch (Exception e) {
            DialogMessage.showWarning("Invalid input! Please check all fields.");
            return null;
        }
    }
    // save data to databse goes from here
    public boolean saveToDatabase() {
        Result r = buildModel();
        if (r == null) return false;
        dao.addResult(r);
        DialogMessage.showSuccess("Result Added Successfully!");
        clearFields();
        loadTableData();
        return true;
    }
    //load data to table
    public void loadTableData() {
        table.clearTable();
        List<Result> list = dao.getAllResults();
        for (Result r : list) {
            double percent = calculator.calculatePercentage(r);
            String grade = calculator.getGrade(percent);
            table.addRow(new Object[]{
                    r.getRollNo(),
                    r.getName(),
                    r.getExamType(),
                    r.getDigitalLogicDesign(),
                    r.getIslamicStudy(),
                    r.getPrincipleOfManagement(),
                    r.getObjectOrientedProgramming(),
                    r.getDatabaseSubject(),
                    r.getExpositoryWriting(),
                    r.getFehmUlQuran(),
                    String.format("%.2f", percent),
                    grade
            });
        }
    }

    // update data method goes fro here
    public boolean updateResult() {
        Result r = buildModel();
        if (r == null) return false;
        dao.updateResult(r);
        DialogMessage.showSuccess("Result Updated Successfully!");
        clearFields();
        loadTableData();
        return true;
    }
    //delete data method goes from here
    public boolean deleteResult() {
        try {
            int roll = Integer.parseInt(rollNo.getText().trim());
            dao.deleteResult(roll);
            DialogMessage.showWarning("Result Deleted Successfully!");
            clearFields();
            loadTableData();
            return true;
        } catch (Exception e) {
            DialogMessage.showWarning("Invalid Roll No!");
            return false;
        }
    }
    private void clearFields() {
        rollNo.setText("");
        name.setText("");
        examType.setText("");
        dld.setText("");
        islamicStudy.setText("");
        pom.setText("");
        oop.setText("");
        databaseSubject.setText("");
        expositoryWriting.setText("");
        fehmUlQuran.setText("");
    }
}