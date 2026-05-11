
import java.util.ArrayList;
import java.util.Scanner;

public class Main
{
    public static int takingInput(int lower, int higher)
    {
        Scanner input = new Scanner(System.in);
        int choice = -1;

        while(choice < lower || choice > higher)
        {
            //Handle mismatch exception.
            try
            {
                choice = input.nextInt();
                if (choice < lower || choice > higher)
                {
                    System.out.print("Invalid choice! Enter again: ");
                }
            }
            catch (Exception e)
            {
                System.out.print("Error! "+e.getMessage()+"\nEnter again: ");
                input.next();
            }

        }
        return choice;
    }
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("\nWelcome to our store!");

        Product juice = new Product("Apple Juice","P1",50);
        Product chocolate = new Product("Chocolate","P2",100);

        Sports_Products bat = new Sports_Products("Bat","P3",3000,"Cricket","Standard");
        Sports_Products ball = new Sports_Products("Football","P4",2000,"Football","Standard");

        Grocery_Products rice = new Grocery_Products("Rice","P5",350,"Grains",1000);
        Grocery_Products mango = new Grocery_Products("Mango","P6",400,"Fruits",1000);
        ArrayList<Product> stockList = new ArrayList<Product>();
        stockList.add(juice);
        stockList.add(chocolate);
        stockList.add(bat);
        stockList.add(ball);
        stockList.add(rice);
        stockList.add(mango);
        Stock stock = new Stock(stockList);

        System.out.print("\nEnter 1 to login\n2 to create new account\n3 for admin portal: ");
        int choice = takingInput(1,3);
        Customer customer = new Customer();
        if (choice == 1)
        {
            System.out.println("-----Login-----");
            customer = Start_App.login(customer);
            customer.giveCart(new Shopping_Cart(1));
            customer.startShopping();
        }
        else if (choice == 2)
        {
            System.out.println("-----New account-----");
            customer = Start_App.createNewAccount(customer);
            customer.giveCart(new Shopping_Cart(1));
            customer.startShopping();
        }
        else
        {
            System.out.println("-----Admin portal-----");
            Admin admin = new Admin();
            admin = admin.login(admin);
        }
    }
}