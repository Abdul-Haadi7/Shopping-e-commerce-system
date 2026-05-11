import java.util.ArrayList;

public class Shopping_Cart
{
    private ArrayList<Product> listOfProducts = new ArrayList<Product>();
    private Customer customer;
    private int number;
    private boolean isAvailable;
    private double totalBill;

    public Shopping_Cart(int number)
    {
        this.number = number;
        this.isAvailable = true;
    }

    public void setCustomer(Customer c)
    {
        this.customer = c;
        this.isAvailable = false;
    }

    public int getNumber()
    {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public boolean getIsAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public ArrayList<Product> getListOfProducts() {
        return listOfProducts;
    }

    public void clearList()
    {
        this.listOfProducts.clear();
    }

    public void addProduct(Product p)
    {
        this.listOfProducts.add(p);
        System.out.println("Product "+p.getProductName()+" added to cart "
                +this.number+"!");
    }
    public void removeProduct(int num)
    {
        System.out.println("'"+this.listOfProducts.get(num).getProductName()+"' removed from cart!");
        this.listOfProducts.remove(num);
    }
    public double findTotal()
    {
        this.totalBill = 0;
        for (Product listOfProduct : this.listOfProducts)
        {
            this.totalBill += listOfProduct.getProductPrice();
        }
        totalBill = this.customer.applyDiscount(this.totalBill);
        return totalBill;
    }
    public void displayOrder()
    {
        for (int i=0; i<listOfProducts.size();i++)
        {
            System.out.println((i+1)+"- "+listOfProducts.get(i).toString());
        }
        totalBill = findTotal();
        System.out.println("Total: "+this.totalBill);
    }
    public int getSizeOfCart(){
        return this.listOfProducts.size();
    }
}
