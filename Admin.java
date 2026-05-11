import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;

public class Admin extends User
{
    private String email, role;
    public Admin() {
        this.email = "---";
        this.role = "---";
    }

    Admin(String userName, String userId, String email, String role)
    {
        super(userName, userId);
        this.email = email;
        this.role = role;
    }
    public Admin login(Admin admin)
    {
        Scanner input = new Scanner(System.in);
        try{
            FileReader fr = new FileReader("Admin Details.txt");
            BufferedReader br = new BufferedReader(fr);
            //Read admin details and parse.
            String[] adminDetails = br.readLine().split(",");
            System.out.print("Enter admin password: ");
            String enteredPassword = input.nextLine();
            if (enteredPassword.equals(adminDetails[4]))
            {
                System.out.println("Welcome dear admin!");
                admin = new Admin(adminDetails[0],adminDetails[1],adminDetails[2],adminDetails[3]);
                adminMenu();
            }
            else {
                System.out.println("Wrong password!");
            }

        }
        catch(Exception e){
            System.out.println("Error! "+e.getMessage());
        }
        return admin;
    }
    public void greet()
    {
        System.out.println("Welcome dear admin!");
    }
    public void showDetails()
    {
        System.out.println("Admin name: "+this.getUserName());
        System.out.println("Admin id: "+this.getUserId());
        System.out.println("Admin email: "+this.email);
        System.out.println("Admin role: "+this.role);
    }
    public void adminMenu()
    {
        System.out.print("Enter\n1-View customer details\n2-To view order history: ");
        int choice = Main.takingInput(1,2);
        if (choice == 1)
        {
            viewCustomerDetails();
        }
        else {
            viewOrderHistory();
        }
    }
    public void viewCustomerDetails()
    {
        Scanner input = new Scanner(System.in);
        boolean found = false;
        int type = Start_App.askingCustomerType(); //St,std,m
        System.out.print("Enter customer ID: ");
        String id = input.nextLine();
        String line = "";
        try{
            if (type == 1)
            {
                FileReader fr = new FileReader("Standard Customers.txt");
                BufferedReader br = new BufferedReader(fr);
                while ((line=br.readLine())!=null)
                {
                    String[] split = line.split(",");
                    if (split[1].equals(id))
                    {
                        found = true;
                        System.out.println(line);
                        break;
                    }
                }
                if (!found){
                    System.out.println("Customer with ID '"+id+"' not found!");
                }
                br.close();
                fr.close();
            }
            else if (type == 2)
            {
                FileReader fr = new FileReader("Student Customers.txt");
                BufferedReader br = new BufferedReader(fr);
                while ((line=br.readLine())!=null)
                {
                    String[] split = line.split(",");
                    if (split[1].equals(id))
                    {
                        found = true;
                        System.out.println(line);
                        break;
                    }
                }
                if (!found){
                    System.out.println("Customer with ID '"+id+"' not found!");
                }
                br.close();
                fr.close();
            }
            else {
                FileReader fr = new FileReader("Member Customers.txt");
                BufferedReader br = new BufferedReader(fr);
                while ((line=br.readLine())!=null)
                {
                    String[] split = line.split(",");
                    if (split[1].equals(id))
                    {
                        found = true;
                        System.out.println(line);
                        break;
                    }
                }
                if (!found){
                    System.out.println("Customer with ID '"+id+"' not found!");
                }
                br.close();
                fr.close();
            }


        }
        catch (Exception e){
            System.out.println("Error! "+e.getMessage());
        }
    }
    public void viewOrderHistory(){
        try{
            FileReader fr = new FileReader("Orders history.txt");
            BufferedReader br = new BufferedReader(fr);
            String line = "";
            System.out.println("\nOrder history: ");
            while ((line = br.readLine())!=null){
                System.out.println(line+"\n");
            }
            br.close();
            fr.close();
        } catch (Exception e) {
            System.out.println("Error! "+e.getMessage());
        }
    }
}
