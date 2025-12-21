package dao;
import model.Student; import model.Instructor; import model.User;
import db.DBConnection; import db.DatabaseException;
import java.sql.*; import java.util.ArrayList; import java.util.List;
public class UserDAO {
    public void createStudent(Student s) throws DatabaseException{
        if(s.getUsername()==null || s.getUsername().trim().isEmpty()) throw new DatabaseException("Username required");
        String sql="INSERT INTO Users(username, full_name, email, role, extra) VALUES(?,?,?,?,?)";
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1,s.getUsername()); ps.setString(2,s.getFullName()); ps.setString(3,s.getEmail());
            ps.setString(4,"STUDENT"); ps.setString(5,s.getPreferredLanguage());
            ps.executeUpdate();
            try(ResultSet keys = ps.getGeneratedKeys()){ if(keys.next()) s.setId(keys.getInt(1)); }
        }catch(SQLException ex){ throw new DatabaseException("Error creating student", ex); }
    }
    public void createInstructor(Instructor i) throws DatabaseException{
        if(i.getUsername()==null || i.getUsername().trim().isEmpty()) throw new DatabaseException("Username required");
        String sql="INSERT INTO Users(username, full_name, email, role, extra) VALUES(?,?,?,?,?)";
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1,i.getUsername()); ps.setString(2,i.getFullName()); ps.setString(3,i.getEmail());
            ps.setString(4,"INSTRUCTOR"); ps.setString(5,i.getExpertise());
            ps.executeUpdate();
            try(ResultSet keys = ps.getGeneratedKeys()){ if(keys.next()) i.setId(keys.getInt(1)); }
        }catch(SQLException ex){ throw new DatabaseException("Error creating instructor", ex); }
    }
    public User findById(int id) throws DatabaseException{
        String sql="SELECT id,username,full_name,email,role,extra FROM Users WHERE id=?";
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){
            ps.setInt(1,id); try(ResultSet rs=ps.executeQuery()){ if(rs.next()){
                String role=rs.getString("role");
                if("STUDENT".equals(role)) return new Student(rs.getInt("id"), rs.getString("username"), rs.getString("full_name"), rs.getString("email"), rs.getString("extra"));
                else return new Instructor(rs.getInt("id"), rs.getString("username"), rs.getString("full_name"), rs.getString("email"), rs.getString("extra"));
            } return null;}
        }catch(SQLException ex){ throw new DatabaseException("Error finding user", ex); }
    }
    public List<String> listAllUsers() throws DatabaseException{
        String sql="SELECT id,username,full_name,email,role,extra FROM Users";
        List<String> out=new ArrayList<>();
        try(Connection c=DBConnection.getConnection(); Statement st=c.createStatement(); ResultSet rs=st.executeQuery(sql)){
            while(rs.next()){ out.add(String.format("%d|%s|%s|%s|%s|%s", rs.getInt("id"), rs.getString("username"), rs.getString("full_name"), rs.getString("email"), rs.getString("role"), rs.getString("extra"))); }
        }catch(SQLException ex){ throw new DatabaseException("Error listing users", ex); }
        return out;
    }
    public void updateUser(User u) throws DatabaseException{
        String sql="UPDATE Users SET username=?, full_name=?, email=?, extra=? WHERE id=?";
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){
            ps.setString(1,u.getUsername()); ps.setString(2,u.getFullName()); ps.setString(3,u.getEmail());
            String extra = (u instanceof Student) ? ((Student)u).getPreferredLanguage() : (u instanceof Instructor ? ((Instructor)u).getExpertise() : "");
            ps.setString(4, extra); ps.setInt(5,u.getId());
            ps.executeUpdate();
        }catch(SQLException ex){ throw new DatabaseException("Error updating user", ex); }
    }
    public void deleteUser(int id) throws DatabaseException{
        String sql="DELETE FROM Users WHERE id=?";
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){ ps.setInt(1,id); ps.executeUpdate(); }catch(SQLException ex){ throw new DatabaseException("Error deleting user", ex); }
    }
}
