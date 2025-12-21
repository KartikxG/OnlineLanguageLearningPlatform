package dao;
import model.Lesson; import db.DBConnection; import db.DatabaseException; import java.sql.*; import java.util.ArrayList; import java.util.List;
public class LessonDAO {
    public void createLesson(Lesson l) throws DatabaseException{
        if(l.getTitle()==null || l.getTitle().trim().isEmpty()) throw new DatabaseException("Lesson title required");
        String sql="INSERT INTO Lessons(course_id, title, content) VALUES(?,?,?)";
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            ps.setInt(1,l.getCourseId()); ps.setString(2,l.getTitle()); ps.setString(3,l.getContent()); ps.executeUpdate();
            try(ResultSet keys=ps.getGeneratedKeys()){ if(keys.next()){} }
        }catch(SQLException ex){ throw new DatabaseException("Error creating lesson", ex); }
    }
    public List<String> listAllLessons() throws DatabaseException{
        String sql="SELECT id,course_id,title FROM Lessons";
        List<String> out=new ArrayList<>(); try(Connection c=DBConnection.getConnection(); Statement st=c.createStatement(); ResultSet rs=st.executeQuery(sql)){
            while(rs.next()) out.add(String.format("%d|%d|%s", rs.getInt("id"), rs.getInt("course_id"), rs.getString("title")));
        }catch(SQLException ex){ throw new DatabaseException("Error listing lessons", ex); } return out;
    }
    public void deleteLesson(int id) throws DatabaseException{ String sql="DELETE FROM Lessons WHERE id=?"; try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){ ps.setInt(1,id); ps.executeUpdate(); }catch(SQLException ex){ throw new DatabaseException("Error deleting lesson", ex); } }
}
