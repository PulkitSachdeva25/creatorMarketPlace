package creatorMarketPlace;
public class Creator implements User {
    private String username ;
    private String bio;
    private String platform;
    private String followercount;
    
    public Creator(String username, String bio, String platform, String followercount) {
        this.username = username;
        this.bio = bio;
        this.platform = platform;
        this.followercount = followercount;
    }
    
    public String getFollowercount() {
        return followercount;
    }
    public void setFollowercount(String followercount) {
        this.followercount = followercount;
    }
    public String getPlatform() {
        return platform;
    }
    public void setPlatform(String platform) {
        this.platform = platform;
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
        System.out.println("==========Creator's Profile===========");
        System.out.println("username: "+username);
        System.out.println("platform: "+platform);
        System.out.println("follower: "+followercount);
        System.out.println("bio: "+bio);
        System.out.println("======================================");
        
        
    }
    
}
