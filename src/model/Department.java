package model;

public class Department{
    private int id;
    private String name;
    private String headOfDepartment;
    private int totalTeachers;
    private int totalClasses;
    //default constructor for the JDBC
    public Department(){}
    //contructor
    public Department(int id,String name,
            String headOfDepartment,int totalTeachers,int totalClasses
            ){
        this.id = id;
        this.name = name;
        this.headOfDepartment = headOfDepartment;
        this.totalTeachers = totalTeachers;
        this.totalClasses = totalClasses;
    }
    
    //getters
    public int getId(){return id;}
    public String getName(){return name;}
    public String getHeadOfDepartment(){return headOfDepartment;}
    public int getTotalTeachers(){return totalTeachers;}
    public int getTotalClasses(){return totalClasses;}
    //setters
    public void setId(int id){this.id = id;}
    public void setName(String name){this.name = name;}
    public void setHeadOfDepartment(String headOfDepartment){this.headOfDepartment = headOfDepartment;}
    public void setTotalTeachers(int totalTeachers){this.totalTeachers = totalTeachers;}
    public void setTotalClasses(int totalClasses){this.totalClasses = totalClasses;}
 }