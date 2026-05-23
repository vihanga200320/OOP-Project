package View;

import javax.swing.*;
import Controller.UserController;
import model.User;

//inheritance
public class AddUserForm extends javax.swing.JPanel {
    
    //Encapsulation
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AddUserForm.class.getName());
            private JTextField txtUsername;
            private JPasswordField txtPassword;
            private JComboBox<String>cmbRole;
            private JButton btnSave,btnBack;
            
            //Abstraction
            private UserController controller =new UserController();
            
    
    public AddUserForm() {
        setLayout(null);
        
        JLabel l1=new JLabel("Username");
        l1.setBounds(30,30,100,25);
        add(l1);
        
        txtUsername=new JTextField();
        txtUsername.setBounds(130,30,150,25);
        add(txtUsername);
        
        JLabel l2=new JLabel("Password");
        l2.setBounds(30,70,100,25);
        add(l2);
        
        txtPassword=new JPasswordField();
        txtPassword.setBounds(130,70,150,25);
        add(txtPassword);
        
        JLabel l3=new JLabel("Role");
        l3.setBounds(30,110,100,25);
        add(l3);
        
        cmbRole=new JComboBox <>();
        //Polymorphism
        cmbRole.addItem("Sales Representative");
        cmbRole.addItem("Stock Supervisor");
        cmbRole.setBounds(130,110,150,25);
        add(cmbRole);
        
        btnSave=new JButton("Save");
        btnSave.setBounds(50,170,100,30);
        add(btnSave);
        
        btnBack =new JButton("Back");
        btnBack.setBounds(170,170,100,30);
        add(btnBack);
        
        //Polymorphism
        //====button action=====
        btnSave.addActionListener(e-> saveUser());
        btnBack.addActionListener(e-> {
            DashboardForm.showPanel("Dashboard");
            
        });
    }
    
    //Encapsulation
    private void saveUser(){
            String username=txtUsername.getText();
            String password= new String (txtPassword.getPassword());
            String role=cmbRole.getSelectedItem().toString();
            
            if(username.isEmpty()||password.isEmpty())
            {
                JOptionPane.showMessageDialog(this,"Please fill all fields");
                return;
            }
                
            //Abstraction
            User u=new User(0,username,password,role);
            //Polymorphism
            boolean result=controller.addUser(u);
            
            if(result){
                JOptionPane.showMessageDialog(this,"User Added Successfully");
                clearFields();
                
            }else{
                JOptionPane.showMessageDialog(this,"Failed to Add User");
            }
        
    }
    
    //Encapsulation
    private void clearFields(){
        txtUsername.setText("");
        txtPassword.setText("");
        cmbRole.setSelectedIndex(0);
    }
}


