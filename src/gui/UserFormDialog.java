package gui;
import javax.swing.*; import java.awt.*;
import model.User; import model.Student; import model.Instructor; import dao.UserDAO; import db.DatabaseException;
public class UserFormDialog extends JDialog {
    private boolean saved=false;
    private JTextField txtUser=new JTextField(20), txtName=new JTextField(20), txtEmail=new JTextField(20), txtExtra=new JTextField(20);
    private JComboBox<String> roleBox = new JComboBox<>(new String[]{"STUDENT","INSTRUCTOR"});
    private int editingId = -1;
    public UserFormDialog(Frame owner, User user){ super(owner, "User Form", true); setLayout(new GridBagLayout()); GridBagConstraints c=new GridBagConstraints(); c.insets=new Insets(4,4,4,4); c.gridx=0; c.gridy=0; add(new JLabel("Username:"),c); c.gridx=1; add(txtUser,c);
        c.gridx=0; c.gridy++; add(new JLabel("Full name:"),c); c.gridx=1; add(txtName,c);
        c.gridx=0; c.gridy++; add(new JLabel("Email:"),c); c.gridx=1; add(txtEmail,c);
        c.gridx=0; c.gridy++; add(new JLabel("Role:"),c); c.gridx=1; add(roleBox,c);
        c.gridx=0; c.gridy++; add(new JLabel("Preference / Expertise:"),c); c.gridx=1; add(txtExtra,c);
        JPanel bp=new JPanel(); JButton save=new JButton("Save"), cancel=new JButton("Cancel"); bp.add(save); bp.add(cancel); c.gridx=0; c.gridy++; c.gridwidth=2; add(bp,c);
        if(user!=null){ editingId=user.getId(); txtUser.setText(user.getUsername()); txtName.setText(user.getFullName()); txtEmail.setText(user.getEmail()); if(user instanceof Student){ roleBox.setSelectedItem("STUDENT"); txtExtra.setText(((Student)user).getPreferredLanguage()); } else { roleBox.setSelectedItem("INSTRUCTOR"); txtExtra.setText(((Instructor)user).getExpertise()); } }
        save.addActionListener(e-> onSave()); cancel.addActionListener(e-> { saved=false; dispose(); });
        pack(); setLocationRelativeTo(owner);
    }
    private void onSave(){
        String username=txtUser.getText().trim(), name=txtName.getText().trim(), email=txtEmail.getText().trim(), extra=txtExtra.getText().trim(), role=(String)roleBox.getSelectedItem();
        if(username.isEmpty()){ JOptionPane.showMessageDialog(this,"Username required"); return; }
        try{ UserDAO udao=new UserDAO();
            if(editingId==-1){
                if("STUDENT".equals(role)){ Student s=new Student(0,username,name,email,extra); udao.createStudent(s); }
                else { Instructor i=new Instructor(0,username,name,email,extra); udao.createInstructor(i); }
            } else {
                User u = udao.findById(editingId);
                if(u==null){ JOptionPane.showMessageDialog(this,"User not found"); return; }
                u.setUsername(username); u.setFullName(name); u.setEmail(email);
                if(u instanceof Student){ ((Student)u).setPreferredLanguage(extra); }
                else if(u instanceof Instructor){ ((Instructor)u).setExpertise(extra); }
                udao.updateUser(u);
            }
            saved=true; dispose();
        }catch(DatabaseException ex){ JOptionPane.showMessageDialog(this,"Error saving user: "+(ex.getCause()!=null?ex.getCause().getMessage():ex.getMessage())); }
    }
    public boolean isSaved(){ return saved; }
}
