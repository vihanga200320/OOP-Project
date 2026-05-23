package model;

//Encapsulaation
public class Product {
    //private variable (data Hiding)
    private int id;
    private String name;
    private int categoryid;
    private double price;
    private int qty;
    private String description;
    
    //Encapsulation
    //Constructor
    public Product( int id,String name,int categoryid,double price,int qty,String description){
        this.id=id;
        this.name = name;
        this.categoryid=categoryid;
        this.price = price;
        this.qty = qty;
        this.description=description;
    }

    // getters & setters
    public int getid(){
        return id;
    }
    public void setid(int id){
        this.id=id;
    }
    public String getname(){
        return name;
    }
    public void setname(String name){
        this.name=name;
    }
    public int getcategoryid(){
        return categoryid;
    }
    public void setcategoryid(int categoryid){
        this.categoryid=categoryid;
    }
    public double getprice(){
        return price;
    }
    public void setprice(double price){
        this.price=price;
    }
    public int getqty(){
        return qty;
    }
    public void setqty(int qty){
        this.qty=qty;
    }
    public String getdescription(){
        return description;
    }
    public void setdescription(String description){
        this.description=description;
    }
}

    
