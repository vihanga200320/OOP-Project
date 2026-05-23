package View;

import model.User;
import model.UserDAO;
import javax.swing.*;

//Inheritance
//loginform class inherites from Jframe
public class LoginForm extends javax.swing.JFrame {
    //Encapsulation
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LoginForm.class.getName());
        private JTextField txtUsername;
        private JPasswordField txtPassword;
        private JButton btnLogin;
        //encapsulation
        private UserDAO userDAO =new UserDAO();

    public LoginForm() {
        setTitle("Electronic Store - Login");
        setSize(400,300);
        setLocationRelativeTo(null);
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        //Abstraction
        initUI();
        setVisible(true);
    }
    //Abstraction
    private void initUI(){

        JLabel lblTitle=new JLabel("Electronic Store");
        lblTitle.setBounds(170,20,100,30);
        add(lblTitle);

        JLabel lblUser=new JLabel("Username:");
        lblUser.setBounds(50,80,100,25);
        add(lblUser);

        txtUsername=new JTextField();
        txtUsername.setBounds(150,80,180,25);
        add(txtUsername);

        JLabel lblPass=new JLabel("Password:");
        lblPass.setBounds(50,120,100,25);
        add(lblPass);

        txtPassword=new JPasswordField();
        txtPassword.setBounds(150,120,180,25);
        add(txtPassword);

        btnLogin=new JButton("Login");
        btnLogin.setBounds(150,170,100,30);
        add(btnLogin);
        //polymorphism
        btnLogin.addActionListener(e->loginAction());
    }

    private void loginAction() {
        //abstraction
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter username and password");
            return;
        }
        //abstraction
        User user = userDAO.login(username, password);

        if (user == null) {
            JOptionPane.showMessageDialog(this,
                    "Invalid username or password");
            return;
        }
        //polymorphism
        JOptionPane.showMessageDialog
        (
                this,
                "Welcome"+ user.getrole());
        //inheritance
        // dashboards
        new DashboardForm(user).setVisible(true);
        this.dispose();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>


    public static void main(String args[]) {
        //polymorphism
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new LoginForm().setVisible(true));
    }

    // Variables declaration - do not modify
    // End of variables declaration
}


