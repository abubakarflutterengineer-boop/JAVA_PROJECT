package model;

public class Admission {

    private int id;
    private int rollNo;
    private String name;
    private String fatherName;
    private String department;
    private String program;
    private String session;
    
    //default constructor for JDBC
    public Admission(){}
    
    // Parameterized constructor
    public Admission(int id, int rollNo, String name, String fatherName,
                     String department, String program, String session) {
        this.id = id;
        this.rollNo = rollNo;
        this.name = name;
        this.fatherName = fatherName;
        this.department = department;
        this.program = program;
        this.session = session;
    }

    // Getters
    public int getId() { return id; }
    public int getRollNo() { return rollNo; }
    public String getName() { return name; }
    public String getFatherName() { return fatherName; }
    public String getDepartment() { return department; }
    public String getProgram() { return program; }
    public String getSession() { return session; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setRollNo(int rollNo) { this.rollNo = rollNo; }
    public void setName(String name) { this.name = name; }
    public void setFatherName(String fatherName) { this.fatherName = fatherName; }
    public void setDepartment(String department) { this.department = department; }
    public void setProgram(String program) { this.program = program; }
    public void setSession(String session) { this.session = session; }
}