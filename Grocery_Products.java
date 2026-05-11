public class Grocery_Products extends Product
{
    private String category;
    private double weightInGrams;

    public Grocery_Products()
    {
        this.category = "---";
        this.weightInGrams = 0;
    }

    public Grocery_Products(String productName, String productId, double productPrice, String category, double weightInGrams) {
        super(productName, productId, productPrice);
        this.category = category;
        this.weightInGrams = weightInGrams;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getWeightInGrams() {
        return weightInGrams;
    }

    public void setWeightInGrams(double weightInGrams)
    {
        this.weightInGrams = weightInGrams;
    }

    @Override
    public String toString() {
        return super.toString()+"\nCategory: " + category+
                ", Weight: " + weightInGrams +" grams";
    }
}
