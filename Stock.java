import java.util.ArrayList;

public class Stock
{
    private static ArrayList<Product> stock = new ArrayList<Product>();

    public Stock(ArrayList<Product> stock)
    {
        this.stock = stock;
    }

    public static void addToStock(Product p)
    {
        stock.add(p);
    }

    public static void removeFromStock(int n)
    {
        stock.remove(n);
    }

    public static ArrayList<Product> getStock()
    {
        return stock;
    }

    public static void setStock(ArrayList<Product> stock) {
        Stock.stock = stock;
    }
    public static void showStock()
    {
        for(int i=0;i<stock.size();i++){
            System.out.println((i+1)+"- "+stock.get(i).toString());
        }
    }
    public static int getStockSize(){
        return stock.size();
    }
    public static Product getSelectedProduct(int n)
    {
        return stock.get(n);
    }
}