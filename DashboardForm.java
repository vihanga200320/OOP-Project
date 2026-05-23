package View;

import javax.swing.*;
import java.awt.*;
import model.User;
import model.Product;
import model.ProductDAO;
import java.util.List;

//Abstraction
public class DashboardForm extends javax.swing.JFrame {
    
    //Encapsulation
    private JButton btnAddProduct;
    private JButton btnSearchProduct;
    private JButton btnAddUser;
    private JButton btnLogout;
    
    //Encapsulation
    private static JPanel mainPanel;
    private static CardLayout card;
    
    //Abstraction
    public DashboardForm(User user) {
        setTitle("TechPoint-DashBoard");
        setSize(600,400);
        setLocationRelativeTo(null);
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        //====main panel====
        card=new CardLayout();
        mainPanel=new JPanel(card);
        JPanel DashboardPanel=new JPanel(null);
        DashboardPanel.setBackground(new Color(230,240,255));
        
        
        JLabel lblTitle =new JLabel("ELECTRONIC STORE");
        lblTitle.setFont(new Font("Arial",Font.BOLD,22));
        lblTitle .setBounds(200,60,300,30);
        DashboardPanel.add(lblTitle);
        
        //====Buttons====
        btnAddProduct=new JButton("Add Product");
        btnAddProduct.setBounds(200,90,200,40);
        DashboardPanel.add(btnAddProduct);
        
        btnSearchProduct=new JButton("Search Product");
        btnSearchProduct.setBounds(200,150,200,40);
        DashboardPanel.add(btnSearchProduct);
        
        btnAddUser=new JButton("Add USer");
        btnAddUser.setBounds(200,210,200,40);
        DashboardPanel.add(btnAddUser);
        
        btnLogout=new JButton("Logout");
        btnLogout.setBounds(200,270,200,40);
        DashboardPanel.add(btnLogout);
        
        //Polymorphism
        //ADD PANELS TO CARD LAYOUT
        mainPanel.add(DashboardPanel,"Dashboard");
        mainPanel.add(new AddProductForm(),"AddProduct");
        mainPanel.add(new SearchProductForm(),"SearchProduct");
        mainPanel.add(new AddUserForm(),"AddUser");
        add(mainPanel);
        showPanel("Dashboard");
        
        //Abstraction
        if (user.getrole().equalsIgnoreCase("Stock Supervisor")){//supervisior permission
            showLowStockAlert();
        }
        
        //====Button Actions====
        //Polymorphism
        //override
        btnAddProduct.addActionListener(e-> showPanel("AddProduct"));
        
        btnSearchProduct.addActionListener(e-> showPanel("SearchProduct"));
            
        btnAddUser.addActionListener(e-> showPanel("AddUser"));
            
        
        btnLogout.addActionListener(e->{
            int confirm=JOptionPane.showConfirmDialog
                    (this,"Are you Sure you want to logout?", "Logout",
                            JOptionPane.YES_NO_OPTION);
            if(confirm==JOptionPane.YES_OPTION){
                new LoginForm().setVisible(true);
                dispose();
            }
            
    });
        
    }
    
    //Encapsulation
    //this method fixes showPanel error
    public static void showPanel(String name){
        card.show(mainPanel,name);
    }
    
    //Abstraction+Encapsulation
    private void showLowStockAlert(){
        //Abstraction
        ProductDAO dao =new ProductDAO();
        List <Product> lowStock = dao.getLowStockProducts(5);
        if(!lowStock.isEmpty()){
            JOptionPane.showMessageDialog(
            this,
                    "Low Stock Alert! Some products are low in stock.",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE
            );
            
        }
    }
}
   
  




    

