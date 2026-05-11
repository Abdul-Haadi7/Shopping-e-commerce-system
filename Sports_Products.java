public class Sports_Products extends Product
{
    private String sportsType, size;

    public Sports_Products()
    {
        this.sportsType = "---";
        this.size = "***";
    }

    public Sports_Products(String productName, String productId, double productPrice, String sportsType, String size) {
        super(productName, productId, productPrice);
        this.sportsType = sportsType;
        this.size = size;
    }

    public void setSportsType(String sportsType) {
        this.sportsType = sportsType;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getSportsType() {
        return sportsType;
    }

    public String getSize() {
        return size;
    }

    @Override
    public String toString() {
        return super.toString() +"\nSports Type: " + sportsType +", Size: " + size;
    }
}
