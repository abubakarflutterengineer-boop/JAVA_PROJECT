package model;

public class Result {

    private int id;
    private int rollNo;
    private String name;
    private String examType;
    private double digitalLogicDesign;
    private double islamicStudy;
    private double principleOfManagement;
    private double objectOrientedProgramming;
    private double databaseSubject;
    private double expositoryWriting;
    private double fehmUlQuran;
    // default constructor for JDBC
    public Result() {}
    // full constructor
    public Result(int id, int rollNo, String name, String examType,
                  double digitalLogicDesign, double islamicStudy,
                  double principleOfManagement, double objectOrientedProgramming,
                  double databaseSubject, double expositoryWriting,
                  double fehmUlQuran) {

        this.id = id;
        this.rollNo = rollNo;
        this.name = name;
        this.examType = examType;
        this.digitalLogicDesign = digitalLogicDesign;
        this.islamicStudy = islamicStudy;
        this.principleOfManagement = principleOfManagement;
        this.objectOrientedProgramming = objectOrientedProgramming;
        this.databaseSubject = databaseSubject;
        this.expositoryWriting = expositoryWriting;
        this.fehmUlQuran = fehmUlQuran;
    }
    //gettters for the code goes from here
    public int getId() { return id; }
    public int getRollNo() { return rollNo; }
    public String getName() { return name; }
    public String getExamType() { return examType; }
    public double getDigitalLogicDesign() { return digitalLogicDesign; }
    public double getIslamicStudy() { return islamicStudy; }
    public double getPrincipleOfManagement() { return principleOfManagement; }
    public double getObjectOrientedProgramming() { return objectOrientedProgramming; }
    public double getDatabaseSubject() { return databaseSubject; }
    public double getExpositoryWriting() { return expositoryWriting; }
    public double getFehmUlQuran() { return fehmUlQuran; }
    //setters goes from here
    public void setId(int id) { this.id = id; }
    public void setRollNo(int rollNo) { this.rollNo = rollNo; }
    public void setName(String name) { this.name = name; }
    public void setExamType(String examType) { this.examType = examType; }
    public void setDigitalLogicDesign(double digitalLogicDesign) { this.digitalLogicDesign = digitalLogicDesign;  }
    public void setIslamicStudy(double islamicStudy) {this.islamicStudy = islamicStudy;}
    public void setPrincipleOfManagement(double principleOfManagement) {this.principleOfManagement = principleOfManagement; }
    public void setObjectOrientedProgramming(double objectOrientedProgramming) { this.objectOrientedProgramming = objectOrientedProgramming; }
    public void setDatabaseSubject(double databaseSubject) {this.databaseSubject = databaseSubject;}
    public void setExpositoryWriting(double expositoryWriting) {   this.expositoryWriting = expositoryWriting; }
    public void setFehmUlQuran(double fehmUlQuran) { this.fehmUlQuran = fehmUlQuran;  }
}