package dao;
import model.Enrollment; import db.DBConnection; import db.DatabaseException; import java.sql.*; import java.util.ArrayList; import java.util.List;
public class EnrollmentDAO {
    // synchronized for thread safety during enroll operations
    public synchronized void enrollStudent(int courseId, int studentId) throws DatabaseException{
        String sql="INSERT INTO Enrollments(course_id, student_id) VALUES(?,?)";
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){ c.setAutoCommit(false);
            ps.setInt(1,courseId); ps.setInt(2,studentId); ps.executeUpdate(); c.commit();
        }catch(SQLException ex){ throw new DatabaseException("Error enrolling student", ex); }
    }
    public List<String> listAllEnrollments() throws DatabaseException{
        String sql="SELECT id,course_id,student_id,enrolled_at FROM Enrollments";
        List<String> out=new ArrayList<>(); try(Connection c=DBConnection.getConnection(); Statement st=c.createStatement(); ResultSet rs=st.executeQuery(sql)){
            while(rs.next()) out.add(String.format("%d|%d|%d|%s", rs.getInt("id"), rs.getInt("course_id"), rs.getInt("student_id"), rs.getString("enrolled_at")));
        }catch(SQLException ex){ throw new DatabaseException("Error listing enrollments", ex); } return out;
    }
    public void deleteEnrollment(int id) throws DatabaseException{ String sql="DELETE FROM Enrollments WHERE id=?"; try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){ ps.setInt(1,id); ps.executeUpdate(); }catch(SQLException ex){ throw new DatabaseException("Error deleting enrollment", ex); } }
}
