package Controller;

import model.UserDAO;
import model.User;
import java.util.List;

//controller layer 
public class UserController {
    //Encapsulation
    //DAO is  object hidden
    private UserDAO userDAO = new UserDAO();

    //add user
    public boolean addUser(User u) {
        return userDAO.createUser(u);
    }

    //login
    public User login(String username, String password) {
        return userDAO.login(username, password);
    }

    //get all users
    public List<User> getAllUsers() {
        return userDAO.getAllUsers();

        
        
    }
}
 