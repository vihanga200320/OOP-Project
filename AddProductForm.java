package View;

import javax.swing.*;
import model.Product;
import Controller.ProductController;

//view layer
//oop concepts such as encapsulation, polymophism, inheritanse,abstraction
//Inheritance
public class AddProductForm extends JPanel {

    //encapsulation
    JTextField txtName, txtCategory, txtPrice, txtQty;
    JTextArea txtDescription;
    JButton btnSave, btnBack;

    //encapsulation
    ProductController controller = new ProductController();

    //constructor
    public AddProductForm() {
        setLayout(null);

        JLabel l1 = new JLabel("Product Name");
        l1.setBounds(30, 40, 100, 25);
        add(l1);

        txtName = new JTextField();
        txtName.setBounds(150, 30, 180, 25);
        add(txtName);

        JLabel l2 = new JLabel("Category ID");
        l2.setBounds(30, 80, 100, 25);
        add(l2);

        txtCategory = new JTextField();
        txtCategory.setBounds(150, 70, 180, 25);
        add(txtCategory);

        JLabel l3 = new JLabel("Price");
        l3.setBounds(30, 120, 100, 25);
        add(l3);

        txtPrice = new JTextField();
        txtPrice.setBounds(150, 110, 180, 25);
        add(txtPrice);

        JLabel l4 = new JLabel("Quantity");
        l4.setBounds(30, 160, 100, 25);
        add(l4);

        txtQty = new JTextField();
        txtQty.setBounds(150, 150, 180, 25);
        add(txtQty);

        JLabel l5 = new JLabel("Description");
        l5.setBounds(30, 200, 100, 25);
        add(l5);

        txtDescription = new JTextArea();
        txtDescription.setBounds(150, 190, 180, 80);
        add(txtDescription);

        btnSave = new JButton("Save");
        btnSave.setBounds(80, 300, 100, 30);
        add(btnSave);

        btnBack = new JButton("Back");
        btnBack.setBounds(200, 300, 100, 30);
        add(btnBack);
        
        //polymorphism
        btnSave.addActionListener(e -> saveProduct());
        btnBack.addActionListener(e -> DashboardForm.showPanel("Dashboard"));
    }

    //abstraction+encapsulation
    //data hiding
    private void saveProduct() {
        try {
            Product p = new Product(
                0,
                txtName.getText(),
                Integer.parseInt(txtCategory.getText()),
                Double.parseDouble(txtPrice.getText()),
                Integer.parseInt(txtQty.getText()),
                txtDescription.getText()
            );
            
            //overriding
            boolean result = controller.addProduct(
                txtName.getText(),
                Integer.parseInt(txtCategory.getText()),
                Double.parseDouble(txtPrice.getText()),
                Integer.parseInt(txtQty.getText()),
                txtDescription.getText()
            );
            
            if (result) {
                JOptionPane.showMessageDialog(this, "Product Added Successfully");
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to Add Product");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input");
        }
    }

    //encapsulation
    private void clearFields() {
        txtName.setText("");
        txtCategory.setText("");
        txtPrice.setText("");
        txtQty.setText("");
        txtDescription.setText("");
    }
}


    

