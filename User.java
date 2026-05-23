package model;

//Encapsulation
public class User {
    // private variables
    private int id;
    private String username;
    private String password;
    private String role;
    
    //Encapsulation
    //Constructor
    public User(int id,String username, String password,String role){
        this.id=id;
        this.username = username;
        this.password = password;
        this.role = role;  
    }

    // getters & setters(id, username,password,role)
    //control access to prive data
    public int getid(){
        return id;
    }
    public void setid(int id){
        this.id=id;
    }
    public String getusername(){
        return username;
    }
    public void setusername(String Username){
        this.username=username;
    }
    public String getpassword(){
        return password;
    }
    public void setpassword(String password){
        this.password=password;
    }
    public String getrole(){
        return role;
    }
    public void setrole(String role){
        this.role=role;
    }
}
