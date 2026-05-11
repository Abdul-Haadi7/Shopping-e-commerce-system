import java.io.BufferedWriter;
import java.io.FileWriter;

public class Customer extends User implements Payment
{
    private String deliveryAddress,phoneNumber;
    private Shopping_Cart cart;

    public Customer()
    {
        this.phoneNumber = "***";
        this.deliveryAddress = "***";
    }

    public Customer(String userName, String userId, String deliveryAddress, String phoneNumber) {
        super(userName, userId);
        this.deliveryAddress = deliveryAddress;
        this.phoneNumber = phoneNumber;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress)
    {
        this.deliveryAddress = deliveryAddress;
    }

    public String getPhoneNumber()
    {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber)
    {
        this.phoneNumber = phoneNumber;
    }
    @Override
    public void greet()
    {
        System.out.println("Welcome dear customer "+this.getUserName()+"!");
    }

    public void showDetails()
    {
        System.out.println("Name: "+this.getUserName()+", ID: "+this.getUserId());
        System.out.println("Phone number: "+this.phoneNumber+", Delivery address: "+this.deliveryAddress);
    }

    public void giveCart(Shopping_Cart c)
    {
        if (c.getIsAvailable())
        {
            this.cart = c;
            c.setCustomer(this);
        }
        else {
            System.out.println("This cart is not available!");
        }
    }
    public void discardCart()
    {
        this.cart = null;
        this.cart.setAvailable(true);
        this.cart.clearList();
        System.out.println("Cart discarded!");
    }
    public void startShopping()
    {
        int num;
        System.out.println(" Lets start shopping!");
        while (true)
        {
            if (Stock.getStockSize()==0)
            {
                break;
            }
            System.out.println("\nList of products in stock: ");
            Stock.showStock();
            System.out.print("Enter product number to buy (0 to exit): ");
            num = Main.takingInput(0,Stock.getStockSize());
            if (num == 0)
            {
                break;
            }
            this.cart.addProduct(Stock.getSelectedProduct(num-1));
            Stock.removeFromStock(num-1);
        }
        confirmOrder();
    }

    @Override
    public double applyDiscount(double total)
    {
        //No discount for standard customer.
        return total;
    }

    @Override
    public void askingPaymentType()
    {
        System.out.print("Choose payment type\n1-Cash on delivery\n2-Credit card: ");
        int paymentType = Main.takingInput(1,2);
    }
    public void confirmOrder()
    {
        System.out.println("\nYour order`s summary: ");
        this.cart.displayOrder();
        int n=0;
        while (true)
        {
            System.out.print("Enter 0 to confirm, 1 to add, 2 to remove any product: ");
            int action = Main.takingInput(0,2);

            if (action == 0)
            {
                break;
            }
            else if (action == 1)
            {
                System.out.println("Items in stock: ");
                Stock.showStock();
                System.out.print("Enter item number to buy (0 to exit): ");
                n=Main.takingInput(0,Stock.getStockSize());
                if (n==0)
                {
                    continue;
                }
                else
                {
                    this.cart.addProduct(Stock.getSelectedProduct(n-1));
                    Stock.removeFromStock(n-1);
                    System.out.println("\nYou order now: ");
                    this.cart.displayOrder();
                }
            }
            else
            {
                System.out.print("Enter item number to remove: ");
                int num = Main.takingInput(1,this.cart.getSizeOfCart());
                Stock.addToStock(this.cart.getListOfProducts().get(num-1));
                this.cart.removeProduct(num-1);
                System.out.println("\nYou order now: ");
                this.cart.displayOrder();
            }
        }
        System.out.println("\nFinal order summary: ");
        this.cart.displayOrder();
        this.askingPaymentType();
        System.out.println("Thank you for shopping!");
        writeOrderToFile();
    }
    public void writeOrderToFile()
    {
        try
        {
            FileWriter fw = new FileWriter("Orders history.txt",true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write("Customer ID: "+this.getUserId()+"\n");
            for (int i=0; i<this.cart.getSizeOfCart();i++)
            {
                bw.write((i+1)+"- "+this.cart.getListOfProducts().get(i).toString()+"\n");
            }
            bw.write("Total bill: "+this.cart.findTotal()+
                    "\n<------------------------------>\n");
            bw.close();
            fw.close();
        } catch (Exception e)
        {
            System.out.println("Error! "+e.getMessage());
        }
    }
}