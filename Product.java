public class Product
{
    private String productName,productId;
    private double productPrice;

    public Product()
    {
        this.productName = "---";
        this.productId = "---";
        this.productPrice = 0;
    }
    public Product(String productName, String productId, double productPrice) {
        this.productName = productName;
        this.productId = productId;
        this.productPrice = productPrice;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    @Override
    public String toString()
    {
        return "Product name: " + productName+", Product Id: " + productId+
                ", Product price: " + productPrice;
    }
}
