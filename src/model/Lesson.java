package model;
public class Lesson {
    private int id; private int courseId; private String title; private String content;
    public Lesson(){} public Lesson(int id,int courseId,String title,String content){
        this.id=id; this.courseId=courseId; this.title=title; this.content=content;
    }
    public int getId(){return id;} public int getCourseId(){return courseId;} public String getTitle(){return title;} public String getContent(){return content;}
    @Override public String toString(){ return String.format("Lesson[id=%d,course=%d,title=%s]", id, courseId, title); }
}
