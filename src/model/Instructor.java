package model;
public class Instructor extends User {
    private String expertise;
    public Instructor(){ super(); }
    public Instructor(int id, String username, String fullName, String email, String expertise){
        super(id, username, fullName, email); this.expertise = expertise;
    }
    public String getExpertise(){return expertise;}
    public void setExpertise(String e){this.expertise=e;}
    @Override public String getRole(){return "Instructor";}
}
