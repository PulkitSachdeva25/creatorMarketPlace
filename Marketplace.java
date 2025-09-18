package creatorMarketPlace;
import java.util.ArrayList;
import java.util.List;
public class Marketplace {
    //Storing all the users wether brand or creator
    private List<User> users;
    // constructor to initalize the list
    public Marketplace() {
        users = new ArrayList<>();
    }
    //method to add the user in the list 
    public void addUser(User user) {
        if (user == null) {
            System.out.println("Username cannot be null");
        }
        else {
            users.add(user);
            System.out.println(user.getUsername()+" added to Marketplace");
        }
    }
    //method to remove the user by username
    public void removeUser(String username) {
        User toRemove = null;
        for(User u : users) {
            if(u.getUsername().equals(username)) {
                toRemove = u;
            }
            
        }
        if(toRemove != null) {
            users.remove(toRemove);
            System.out.println(username+ " is removed from Market");
        }
        else
        System.out.println(username+ " does not exist");
        
    }
    public void displayList() {
        if(users.isEmpty()) {
            System.out.println("No users are there in marketplace");
        }
        else
        
        for(User u:users) {
            System.out.println("List of users " +u.getUsername());
        }
    }
}
