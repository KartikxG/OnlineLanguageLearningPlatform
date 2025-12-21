package model;
public abstract class User {
    protected int id;
    protected String username;
    protected String fullName;
    protected String email;

    public User() {}
    public User(int id, String username, String fullName, String email) {
        this.id = id; this.username = username; this.fullName = fullName; this.email = email;
    }
    public int getId(){return id;} public void setId(int id){this.id=id;}
    public String getUsername(){return username;} public void setUsername(String u){this.username=u;}
    public String getFullName(){return fullName;} public void setFullName(String f){this.fullName=f;}
    public String getEmail(){return email;} public void setEmail(String e){this.email=e;}
    public abstract String getRole();
    @Override public String toString(){ return String.format("%s[id=%d,username=%s]", getRole(), id, username); }
}
