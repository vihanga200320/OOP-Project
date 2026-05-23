package model;

import Database.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

//this class follows DAO
//it handles all database operations realated to product.
//database logic is seperate from UI and Controller
public class ProductDAO {
    // INSERT product
    //Encapsulation and Abstaction
    public boolean addProduct(Product p) {
        //sql query to inset product
        String sql = "INSERT INTO products (name, categoryid, price, qty, description) VALUES (?,?,?,?,?)";
        //abstraction
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
           //Encapsulation
            ps.setString (1,p.getname());
            ps.setInt (2,p.getcategoryid());
            ps.setDouble (3,p.getprice());
            ps.setInt (4,p.getqty());
            ps.setString (5,p.getdescription());
            
            //if insert is success
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            //Exception handling
            e.printStackTrace();
            return false;
        }
    }

    // UPDATE product
    public boolean updateProduct(Product p) {
        String sql = "UPDATE products SET name=?, categoryid=?, price=?, qty=?, description=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString (1,p.getname());
            ps.setInt (2,p.getcategoryid());
            ps.setDouble (3,p.getprice());
            ps.setInt (4,p.getqty());
            ps.setString (5,p.getdescription());
            ps.setInt (6,p.getid());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
       
    // DELETE product
    public boolean deleteProduct(int id) {
        String sql = "DELETE FROM products WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1,id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // SEARCH product
    public List<Product> searchProduct(String keyword) {
        List<Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products WHERE name LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                products.add(new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("categoryid"),
                        rs.getDouble("price"),
                        rs.getInt("qty"),
                        rs.getString("description")
                )
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }

    // GET all products
    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                products.add(new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("categoryid"),
                        rs.getDouble("price"),
                        rs.getInt("qty"),
                        rs.getString("description")
                )
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
}
    
    //low stock products 
    public List <Product> getLowStockProducts(int limit) {
        List <Product> products =new ArrayList<>();
        
        String sql="SELECT * FROM Products WHERE qty<=?";
        
        try(Connection con =DBConnection.getConnection();
            PreparedStatement ps =con.prepareStatement(sql)){
            
            ps.setInt(1, limit);
            ResultSet rs = ps. executeQuery();
            
                while (rs.next()) {
                        products.add(new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("categoryid"),
                        rs.getDouble("price"),
                        rs.getInt("qty"),
                        rs.getString("description")
                )
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }
}
