package creatorMarketPlace;
public class Brand implements User {
    
    private String username ;
    private String bio;
    private String company;
    
    public Brand(String username, String bio, String company) {
        super();
        this.username = username;
        this.bio = bio;
        this.company = company;
    }
    public String getCompany() {
        return company;
    }
    public void setCompany(String company) {
        this.company = company;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public void setBio(String bio) {
        this.bio = bio;
    }
    @Override
    public String getUsername() {
        // TODO Auto-generated method stub
        return null;
    }
    @Override
    public String getBio() {
        // TODO Auto-generated method stub
        return null;
    }
    @Override
    public void displayProfile() {
        System.out.println("======================================");
        System.out.println("============Brand's Profile===========");
        System.out.println("username: "+username);
        System.out.println("company: "+company);
        System.out.println("bio: "+bio);
        System.out.println("======================================");
        
    }
    
}
