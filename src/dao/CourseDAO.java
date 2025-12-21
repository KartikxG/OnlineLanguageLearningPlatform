package dao;
import model.Course; import db.DBConnection; import db.DatabaseException; import java.sql.*; import java.util.ArrayList; import java.util.List;
public class CourseDAO {
    public void createCourse(Course cobj) throws DatabaseException{
        if(cobj.getTitle()==null || cobj.getTitle().trim().isEmpty()) throw new DatabaseException("Course title required");
        String sql="INSERT INTO Courses(title, description, instructor_id) VALUES(?,?,?)";
        try(Connection conn=DBConnection.getConnection(); PreparedStatement ps=conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1,cobj.getTitle()); ps.setString(2,cobj.getDescription()); ps.setInt(3,cobj.getInstructorId());
            ps.executeUpdate(); try(ResultSet keys=ps.getGeneratedKeys()){ if(keys.next()) cobj.setId(keys.getInt(1)); }
        }catch(SQLException ex){ throw new DatabaseException("Error creating course", ex); }
    }
    public List<String> listAllCourses() throws DatabaseException{
        String sql="SELECT id,title,description,instructor_id FROM Courses";
        List<String> out=new ArrayList<>();
        try(Connection c=DBConnection.getConnection(); Statement st=c.createStatement(); ResultSet rs=st.executeQuery(sql)){
            while(rs.next()) out.add(String.format("%d|%s|%s|%d", rs.getInt("id"), rs.getString("title"), rs.getString("description"), rs.getInt("instructor_id")));
        }catch(SQLException ex){ throw new DatabaseException("Error listing courses", ex); }
        return out;
    }
    public void updateCourse(Course cobj) throws DatabaseException{
        String sql="UPDATE Courses SET title=?, description=?, instructor_id=? WHERE id=?";
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){
            ps.setString(1,cobj.getTitle()); ps.setString(2,cobj.getDescription()); ps.setInt(3,cobj.getInstructorId()); ps.setInt(4,cobj.getId());
            ps.executeUpdate();
        }catch(SQLException ex){ throw new DatabaseException("Error updating course", ex); }
    }
    public void deleteCourse(int id) throws DatabaseException{
        String sql="DELETE FROM Courses WHERE id=?";
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){ ps.setInt(1,id); ps.executeUpdate(); }catch(SQLException ex){ throw new DatabaseException("Error deleting course", ex); }
    }
}
