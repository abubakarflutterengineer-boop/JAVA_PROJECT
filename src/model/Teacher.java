package model;


public class Teacher{
    private int id;
    private String name;
    private String department;
    private String subject;
    private String phoneNumber;
    private String email;
    private String qualification;
    private String experience;
    
    //defualt constructor for the JDBC
    public Teacher(){}
    
    //construcotor
    public Teacher(int id,String name,String department,String subject,
            String phoneNumber,String email,String qualification,
            String experience
            ){
        this.id = id;
        this.name = name;
        this.department = department;
        this.subject = subject;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.qualification = qualification;
        this.experience = experience;
    }
    
    //getters
    public int getId(){return id;}
    public String getName(){return name;}
    public String getDepartment(){return department;}
    public String getSubject(){return subject;}
    public String getPhoneNumber(){return phoneNumber;}
    public String getEmail(){return email;}
    public String getQualification(){return qualification;}
    public String getExperience(){return experience;}
    
    //setters
    public void setId(int id){this.id = id;}
    public void setName(String name) {this.name = name;}
    public void setDepartment(String department){this.department = department;}
    public void setSubject(String subject){this.subject = subject;}
    public void setPhoneNumber(String phoneNumber){this.phoneNumber = phoneNumber;}
    public void setEmail(String email){this.email = email;}
    public void setQualification(String qualification){this.qualification = qualification;}
    public void setExperience(String experience){this.experience = experience;}
}