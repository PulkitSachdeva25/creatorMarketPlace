package creatorMarketPlace;
public class Opportunity {
    private String title ;
    private String description ;
    private String category ;
    private Brand postedBy  ;
    
    
    
    public Opportunity(String title, String description, String category, Brand postedBy) {
        super();
        this.title = title;
        this.description = description;
        this.category = category;
        this.postedBy = postedBy;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public Brand getPostedBy() {
        return postedBy;
    }
    public void setPostedBy(Brand postedBy) {
        this.postedBy = postedBy;
    }
    
    
}
