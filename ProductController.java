package Controller;

import model.ProductDAO;
import model.Product;
import java.util.List;

//Controller in MVC
public class ProductController {
    
    //Encapsulation
    //hide in inside the controller
    private ProductDAO productDAO=new ProductDAO();
        
    //Add product
    //overloading
    public boolean addProduct(String name,int categoryId, double price, int qty, String description) {
        Product p=new Product(0,name, categoryId,price, qty,description);
        return productDAO.addProduct(p);
    }
    
    //update product
    public boolean updateProduct(Product p) {
        return productDAO.updateProduct(p);
    }
    
    //delete product
    public boolean deleteProduct(int id) {
        return productDAO.deleteProduct(id);
    }

    //search product
    public List<Product> searchProduct(String keyword) {
        return productDAO.searchProduct(keyword);
    }

    //get all products
    public List<Product> getAllProducts() {
        return productDAO.getAllProducts();

    }
    }