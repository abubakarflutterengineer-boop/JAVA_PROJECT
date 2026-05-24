package model;

public class Classes{
    private int id;
    private String className;
    private String department;
    private int semester;
    private String section;
    private int totalStudents;
    
    //default constructor for JDBC
    public Classes(){}
    
    //constructor
    public Classes(int id,String className,String department,int semester,String section,
            int totalStudents
            ){
        this.id = id;
        this.className = className;
        this.department = department;
        this.semester = semester;
        this.section = section;
        this.totalStudents = totalStudents;
    }
    
    //getters
    public int getId(){return id;}
    public String getClassName(){return className;}
    public String getDepartment(){return department;}
    public int getSemester(){return semester;}
    public String getSection(){return section;}
    public int getTotalStudents(){return totalStudents;}
    //setters
    public void setId(int id){this.id = id;}
    public void setClassName(String className){this.className = className;}
    public void setDepartment(String department){this.department = department;}
    public void setSemester(int semester){this.semester = semester;}
    public void setSection(String section){this.section = section;}
    public void setTotalStudents(int totalStudents){this.totalStudents = totalStudents;}
}