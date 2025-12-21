package model;
public class Student extends User implements Enrollable {
    private String preferredLanguage;
    public Student(){ super(); }
    public Student(int id, String username, String fullName, String email, String preferredLanguage){
        super(id, username, fullName, email); this.preferredLanguage = preferredLanguage;
    }
    public String getPreferredLanguage(){return preferredLanguage;}
    public void setPreferredLanguage(String p){this.preferredLanguage=p;}
    @Override public String getRole(){return "Student";}
    @Override public void enroll(int courseId){ System.out.println(getFullName()+" enroll->"+courseId); }
}
