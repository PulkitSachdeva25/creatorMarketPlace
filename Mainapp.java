package creatorMarketPlace;
import java.util.Scanner;
public class Mainapp {
    public static void main(String[] args) {
        
        //String username;
        //String bio ;
        //String platform ; 
        //String followerCount;
        //
        //Scanner sc = new Scanner(System.in);
        //System.out.print(" Enter the username: ");
        //username = sc.nextLine();
        //System.out.println("Enter the Bio: ");
        //bio = sc.nextLine();
        //System.out.print("Enter the platform: ");
        //platform = sc.nextLine();
        //System.out.print("Enter the follower Count(you can use k or m suffix): ");
        //followerCount = sc.nextLine();
        //comment one for testing the git branch 
        //Another test for new git branch created from gui
        Creator c1 = new Creator("Pulkit", "I am a FPS games streamer", "Youtube", "125K");
        c1.displayProfile();
        Marketplace m1 = new Marketplace();
        m1.addUser(c1);
        m1.displayList();
        
        
        
        
        
        
        
    }
}
