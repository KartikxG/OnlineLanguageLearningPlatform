package gui;
import javax.swing.*; import javax.swing.table.DefaultTableModel;
import java.awt.*; import java.awt.event.*;
import java.util.List;
import dao.UserDAO; import dao.CourseDAO; import dao.LessonDAO; import dao.EnrollmentDAO; import db.DatabaseException;
import model.Student; import model.Instructor; import model.User; import model.Course;

public class MainWindow extends JFrame {
    private JTabbedPane tabs = new JTabbedPane();
    private JProgressBar progressBar = new JProgressBar(0,100);
    public MainWindow(){ setTitle("Online Language Learning Platform - Review 2"); setSize(1000,600); setLocationRelativeTo(null); setDefaultCloseOperation(EXIT_ON_CLOSE);
        initUI(); startLoader();
    }
    private void initUI(){
        JPanel top = new JPanel(new BorderLayout()); top.add(new JLabel("Online Language Learning Platform (Review 2)"), BorderLayout.WEST); top.add(progressBar, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);
        tabs.addTab("Users", buildUsersPanel());
        tabs.addTab("Courses", buildCoursesPanel());
        tabs.addTab("Lessons", buildLessonsPanel());
        tabs.addTab("Enrollments", buildEnrollmentsPanel());
        add(tabs, BorderLayout.CENTER);
    }

    // Users tab with JTable and CRUD
    private JPanel buildUsersPanel(){
        JPanel p = new JPanel(new BorderLayout());
        String[] cols = {"ID","Username","Full Name","Email","Role","Extra"};
        DefaultTableModel model = new DefaultTableModel(cols,0){ public boolean isCellEditable(int r,int c){return false;} };
        JTable table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        JPanel btns = new JPanel();
        JButton add = new JButton("Add User"), edit = new JButton("Edit Selected"), del = new JButton("Delete Selected"), refresh = new JButton("Refresh");
        btns.add(add); btns.add(edit); btns.add(del); btns.add(refresh);
        refresh.addActionListener(e-> loadUsers(model));
        add.addActionListener(e-> {
            UserFormDialog d = new UserFormDialog(this, null);
            d.setVisible(true);
            if(d.isSaved()){ loadUsers(model); }
        });
        edit.addActionListener(e-> {
            int r = table.getSelectedRow(); if(r==-1){ JOptionPane.showMessageDialog(this,"Select a user"); return; }
            int id = Integer.parseInt(model.getValueAt(r,0).toString());
            try{ UserDAO udao = new UserDAO(); User u = udao.findById(id); UserFormDialog d = new UserFormDialog(this,u); d.setVisible(true); if(d.isSaved()) loadUsers(model);
            }catch(DatabaseException ex){ JOptionPane.showMessageDialog(this,"Error: "+(ex.getCause()!=null?ex.getCause().getMessage():ex.getMessage())); }
        });
        del.addActionListener(e-> {
            int r = table.getSelectedRow(); if(r==-1){ JOptionPane.showMessageDialog(this,"Select a user"); return; }
            int id = Integer.parseInt(model.getValueAt(r,0).toString());
            int ok = JOptionPane.showConfirmDialog(this,"Delete user id "+id+"?","Confirm",JOptionPane.YES_NO_OPTION);
            if(ok==JOptionPane.YES_OPTION){ try{ new UserDAO().deleteUser(id); loadUsers(model); JOptionPane.showMessageDialog(this,"Deleted"); }catch(DatabaseException ex){ JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage()); } }
        });
        p.add(sp, BorderLayout.CENTER); p.add(btns, BorderLayout.SOUTH); loadUsers(model);
        return p;
    }

    // Courses tab
    private JPanel buildCoursesPanel(){
        JPanel p = new JPanel(new BorderLayout());
        String[] cols = {"ID","Title","Description","InstructorId"};
        DefaultTableModel model = new DefaultTableModel(cols,0){ public boolean isCellEditable(int r,int c){return false;} };
        JTable table = new JTable(model); JScrollPane sp = new JScrollPane(table);
        JPanel btns = new JPanel(); JButton add = new JButton("Add Course"), edit = new JButton("Edit Selected"), del = new JButton("Delete Selected"), refresh = new JButton("Refresh");
        btns.add(add); btns.add(edit); btns.add(del); btns.add(refresh);
        refresh.addActionListener(e-> loadCourses(model));
        add.addActionListener(e->{ CourseFormDialog d = new CourseFormDialog(this, null); d.setVisible(true); if(d.isSaved()) loadCourses(model); });
        edit.addActionListener(e->{ int r = table.getSelectedRow(); if(r==-1){ JOptionPane.showMessageDialog(this,"Select a course"); return;} int id = Integer.parseInt(model.getValueAt(r,0).toString()); try{ CourseDAO cdao = new CourseDAO(); Course c = new Course(); c.setId(id); c.setTitle(model.getValueAt(r,1).toString()); c.setDescription(model.getValueAt(r,2).toString()); c.setInstructorId(Integer.parseInt(model.getValueAt(r,3).toString())); CourseFormDialog d=new CourseFormDialog(this,c); d.setVisible(true); if(d.isSaved()) loadCourses(model);}catch(Exception ex){ JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage()); } });
        del.addActionListener(e->{ int r=table.getSelectedRow(); if(r==-1){ JOptionPane.showMessageDialog(this,"Select a course"); return;} int id=Integer.parseInt(model.getValueAt(r,0).toString()); int ok=JOptionPane.showConfirmDialog(this,"Delete course id "+id+"?","Confirm",JOptionPane.YES_NO_OPTION); if(ok==JOptionPane.YES_OPTION){ try{ new CourseDAO().deleteCourse(id); loadCourses(model); JOptionPane.showMessageDialog(this,"Deleted"); }catch(DatabaseException ex){ JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage()); } } });
        p.add(sp, BorderLayout.CENTER); p.add(btns, BorderLayout.SOUTH); loadCourses(model); return p;
    }

    private JPanel buildLessonsPanel(){
        JPanel p = new JPanel(new BorderLayout());
        JTextArea ta = new JTextArea(); ta.setEditable(false); p.add(new JScrollPane(ta), BorderLayout.CENTER);
        JPanel btns = new JPanel(); JButton add = new JButton("Add Sample Lesson"); JButton refresh = new JButton("Refresh"); btns.add(add); btns.add(refresh);
        add.addActionListener(e->{ try{ new LessonDAO().createLesson(new model.Lesson(0,1,"Lesson 1","Content")); JOptionPane.showMessageDialog(this,"Added"); }catch(DatabaseException ex){ JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage()); } });
        refresh.addActionListener(e->{ try{ ta.setText(String.join("\\n", new LessonDAO().listAllLessons())); }catch(DatabaseException ex){ JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage()); } });
        p.add(btns, BorderLayout.SOUTH); return p;
    }

    private JPanel buildEnrollmentsPanel(){
        JPanel p = new JPanel(new BorderLayout());
        JTextArea ta = new JTextArea(); ta.setEditable(false); p.add(new JScrollPane(ta), BorderLayout.CENTER);
        JPanel btns = new JPanel(); JButton enroll = new JButton("Enroll Student 1 -> Course 1 (threaded)"); JButton refresh = new JButton("Refresh"); JButton del = new JButton("Delete Last");
        btns.add(enroll); btns.add(refresh); btns.add(del);
        enroll.addActionListener(e->{ new Thread(()->{ try{ new EnrollmentDAO().enrollStudent(1,1); SwingUtilities.invokeLater(()->JOptionPane.showMessageDialog(this,"Enrolled")); }catch(DatabaseException ex){ SwingUtilities.invokeLater(()->JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage())); } }).start(); });
        refresh.addActionListener(e->{ try{ ta.setText(String.join("\\n", new EnrollmentDAO().listAllEnrollments())); }catch(DatabaseException ex){ JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage()); } });
        del.addActionListener(e->{ try{ java.util.List<String> list = new EnrollmentDAO().listAllEnrollments(); if(list.isEmpty()){ JOptionPane.showMessageDialog(this,"No enrollments"); return;} String last = list.get(list.size()-1); int id = Integer.parseInt(last.split("\\|")[0]); new EnrollmentDAO().deleteEnrollment(id); JOptionPane.showMessageDialog(this,"Deleted"); }catch(DatabaseException ex){ JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage()); } });
        p.add(btns, BorderLayout.SOUTH); return p;
    }

    private void loadUsers(DefaultTableModel model){ model.setRowCount(0); try{ UserDAO udao = new UserDAO(); for(String r: udao.listAllUsers()){ String[] parts = r.split("\\|"); model.addRow(new Object[]{parts[0],parts[1],parts[2],parts[3],parts[4],parts[5]}); } }catch(DatabaseException ex){ JOptionPane.showMessageDialog(this,"Error loading users: "+(ex.getCause()!=null?ex.getCause().getMessage():ex.getMessage())); } }

    private void loadCourses(DefaultTableModel model){ model.setRowCount(0); try{ CourseDAO cdao = new CourseDAO(); for(String r: cdao.listAllCourses()){ String[] p = r.split("\\|"); model.addRow(new Object[]{p[0],p[1],p[2],p[3]}); } }catch(DatabaseException ex){ JOptionPane.showMessageDialog(this,"Error loading courses: "+ex.getMessage()); } }

    private void startLoader(){ progressBar.setStringPainted(true); threads.LoaderThread loader = new threads.LoaderThread(progressBar); loader.start(); }
}
