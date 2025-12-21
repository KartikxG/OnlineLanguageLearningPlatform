package gui;
import javax.swing.*; import java.awt.*;
import model.Course; import dao.CourseDAO; import db.DatabaseException;
public class CourseFormDialog extends JDialog {
    private boolean saved=false;
    private JTextField txtTitle=new JTextField(20), txtDesc=new JTextField(20), txtInstr=new JTextField(6);
    private int editingId=-1;
    public CourseFormDialog(Frame owner, Course course){ super(owner,"Course Form",true); setLayout(new GridBagLayout()); GridBagConstraints c=new GridBagConstraints(); c.insets=new Insets(4,4,4,4); c.gridx=0; c.gridy=0; add(new JLabel("Title:"),c); c.gridx=1; add(txtTitle,c);
        c.gridx=0; c.gridy++; add(new JLabel("Description:"),c); c.gridx=1; add(txtDesc,c);
        c.gridx=0; c.gridy++; add(new JLabel("Instructor ID:"),c); c.gridx=1; add(txtInstr,c);
        JPanel bp=new JPanel(); JButton save=new JButton("Save"), cancel=new JButton("Cancel"); bp.add(save); bp.add(cancel); c.gridx=0; c.gridy++; c.gridwidth=2; add(bp,c);
        if(course!=null){ editingId=course.getId(); txtTitle.setText(course.getTitle()); txtDesc.setText(course.getDescription()); txtInstr.setText(String.valueOf(course.getInstructorId())); }
        save.addActionListener(e-> onSave()); cancel.addActionListener(e-> { saved=false; dispose(); });
        pack(); setLocationRelativeTo(owner);
    }
    private void onSave(){ String title=txtTitle.getText().trim(), desc=txtDesc.getText().trim(), instr=txtInstr.getText().trim();
        if(title.isEmpty()){ JOptionPane.showMessageDialog(this,"Title required"); return; }
        try{ CourseDAO cdao=new CourseDAO();
            if(editingId==-1){
                Course c=new Course(0,title,desc, instr.isEmpty()?0:Integer.parseInt(instr));
                cdao.createCourse(c);
            } else {
                Course c=new Course(); c.setId(editingId); c.setTitle(title); c.setDescription(desc); c.setInstructorId(instr.isEmpty()?0:Integer.parseInt(instr));
                cdao.updateCourse(c);
            }
            saved=true; dispose();
        }catch(DatabaseException ex){ JOptionPane.showMessageDialog(this,"Error saving course: "+(ex.getCause()!=null?ex.getCause().getMessage():ex.getMessage())); } catch(NumberFormatException nfe){ JOptionPane.showMessageDialog(this,"Instructor ID must be a number"); }
    }
    public boolean isSaved(){ return saved; }
}
