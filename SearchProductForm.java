package View;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import Controller.ProductController;
import model.Product;
import java.util.List;

public class SearchProductForm extends javax.swing.JPanel {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SearchProductForm.class.getName());
            private JTextField txtSearch ,txtname,txtcategory,txtprice,txtQty;
            private JTextArea txtDescription;
            private JTable table;
            private DefaultTableModel model;
            private JButton btnSearch,btnBack,btnUpdate;
            
            private ProductController controller=new ProductController();
            
    
    public SearchProductForm() {
        setLayout(null);
        
        JLabel lblSearch=new JLabel("Search Producct");
        lblSearch.setBounds(20,20,120,25);
        add(lblSearch);
        
        txtSearch=new JTextField();
        txtSearch.setBounds(140,20,200,25);
        add(txtSearch);
        
        btnSearch=new JButton("Search");
        btnSearch.setBounds(360,20,100,25);
        add(btnSearch);
        
        btnBack=new JButton("Back");
        btnBack.setBounds(480,20,100,25);
        add(btnBack);
        
        
        //====table====
        model=new DefaultTableModel();
        model.setColumnIdentifiers(
                new String[]
                {
                    "ID","Name","Category","Price","Qty","Description"
                }
                );
                
                table=new JTable(model);
                JScrollPane sp = new JScrollPane(table);
                sp.setBounds(20,70,650,260);
                add(sp);
                
                //TextFields for update
                txtname = new JTextField();
                txtname.setBounds(20, 350, 100, 25);
                add(txtname);

                txtcategory = new JTextField();
                txtcategory.setBounds(130, 350, 100, 25);
                add(txtcategory);

                txtprice = new JTextField();
                txtprice.setBounds(240, 350, 100, 25);
                add(txtprice);

                txtQty = new JTextField();
                txtQty.setBounds(350, 350, 100, 25);
                add(txtQty);

                txtDescription = new JTextArea();
                txtDescription.setBounds(460, 350, 200, 50);
                add(txtDescription);

                 // Update button
                btnUpdate = new JButton("Update");
                btnUpdate.setBounds(670, 350, 100, 25);
                add(btnUpdate);
                
                //====button action====
                btnSearch.addActionListener(e-> SearchProduct());
                btnBack.addActionListener(e-> DashboardForm.showPanel("Dashboard"));
                btnUpdate.addActionListener(e->updateProduct());
                
                loadProductTable();
               }
               
               private void SearchProduct(){
                   model.setRowCount(0);
                   
                   String keyword =txtSearch.getText().trim();
                   List<Product>list;
                   
                   if(keyword.isEmpty()){
                       list=controller.getAllProducts();
                   }else{
                       list=controller.searchProduct(keyword);
                   }
                   
                   for(Product p:list){
                       model.addRow(new Object[]{
                           p.getid(),
                           p.getname(),
                           p.getcategoryid(),
                           p.getprice(),
                           p.getqty(),
                           p.getdescription()
                       });
                   }
               }
               
                   
                   private void updateProduct(){
                       int selectedRow = table.getSelectedRow();
                       if (selectedRow != -1){
                           int id =(int)model.getValueAt (selectedRow, 0);
                           String name =txtname.getText();
                           int categoryid =Integer .parseInt (txtcategory.getText());
                           double price = Double.parseDouble (txtprice.getText());
                           int qty = Integer.parseInt (txtQty.getText());
                           String description = txtDescription.getText();
                           
                           Product p =new Product (id,name, categoryid, price, qty, description);
                           boolean result=controller.updateProduct(p);
                           if (result){
                               JOptionPane.showMessageDialog(this, "product updated Successfully");
                               loadProductTable();
                           }else{
                               JOptionPane. showMessageDialog(this,"Update Failed");
                           }
                       }
                   }
                       
                       
                       private void loadProductTable(){
                           model.setRowCount(0);
                           List<Product>products = controller.getAllProducts();
                           for(Product p: products){
                               model.addRow(new Object[]{
                                   p.getid(),
                                   p.getname(),
                                   p.getcategoryid(),
                                   p.getprice(),
                                   p.getqty(),
                                   p.getdescription()
                                   
                               });
                           }
                       }
}
                       
               

               

               


    
   
 
        


