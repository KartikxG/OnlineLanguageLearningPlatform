package model;
import java.time.LocalDateTime;
public class Enrollment {
    private int id; private int courseId; private int studentId; private LocalDateTime enrolledAt;
    public Enrollment(){} public Enrollment(int id,int courseId,int studentId){
        this.id=id; this.courseId=courseId; this.studentId=studentId; this.enrolledAt=LocalDateTime.now();
    }
    public int getId(){return id;} public int getCourseId(){return courseId;} public int getStudentId(){return studentId;} public LocalDateTime getEnrolledAt(){return enrolledAt;}
    @Override public String toString(){ return String.format("Enrollment[id=%d,course=%d,student=%d]", id,courseId,studentId); }
}
