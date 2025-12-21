package model;
import java.util.ArrayList; import java.util.List;
public class Course {
    private int id; private String title; private String description; private int instructorId;
    private List<Lesson> lessons = new ArrayList<>();
    public Course(){} public Course(int id, String title, String description, int instructorId){
        this.id=id; this.title=title; this.description=description; this.instructorId=instructorId;
    }
    public int getId(){return id;} public void setId(int id){this.id=id;}
    public String getTitle(){return title;} public void setTitle(String t){this.title=t;}
    public String getDescription(){return description;} public void setDescription(String d){this.description=d;}
    public int getInstructorId(){return instructorId;} public void setInstructorId(int i){this.instructorId=i;}
    public List<Lesson> getLessons(){return lessons;} public void addLesson(Lesson l){lessons.add(l);}
    @Override public String toString(){ return String.format("Course[id=%d,title=%s]", id, title); }
}
