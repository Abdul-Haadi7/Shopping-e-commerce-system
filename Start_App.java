import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class Start_App
{
    private static double studentDiscount = 5;
    private static double goldMemberDiscount = 7;
    private static double platinumMemberDiscount = 10;

    public static int askingCustomerType()
    {
        System.out.print("Choose your customer type\n1-Standard\n2-Student\n3-Member: ");
        int choice = Main.takingInput(1,3);
        return choice;
    }
    private static Boolean checkingIfIdIsTaken(BufferedReader br, String id)
    {   boolean isTaken = false;
        String line = "";
        try{
            while ((line = br.readLine()) != null && !line.isEmpty())
            {
                String[] split = line.split(",");
                //ID is always stored in number 2
                if (split[1].equals(id))
                {
                    isTaken = true;
                    break;
                }
            }
        }
        catch (Exception e){
            System.out.println("Error! "+e.getMessage());
        }

        return isTaken;
    }
    public static Customer login(Customer customer)
    {
        //Customer will be made according to user choice, showing runtime polymorphism.
        int choice = askingCustomerType();
        if (choice == 1)
        {
            customer = loginStandard(customer);
        }
        else if (choice == 2)
        {
            customer = loginStudent(customer);
        }
        else {
            customer = loginMember(customer);
        }
        return customer;
    }

    private static Customer loginStandard(Customer customer)
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter user id: ");
        String id = input.nextLine();

        //First check if the given id exists in record.
        boolean found = false;
        String realPassword = "";
        int choice = 0;
        String[] split = new String[5];
        try{
            FileReader fr = new FileReader("Standard Customers.txt");
            BufferedReader br = new BufferedReader(fr);
            String line = "";
            while ((line=br.readLine())!=null)
            {
                split = line.split(",");
                if (split[1].equals(id))
                {
                    //If found so store the password.
                    found = true;
                    realPassword = split[4];
                    break;
                }
            }
            br.close();
            fr.close();
        }
        catch (Exception e)
        {
            System.out.println("Error! "+e.getMessage());
        }
        //If id exists, check password
        if (found)
        {
            System.out.print("Enter password: ");
            String password = input.nextLine();
            if (password.equals(realPassword))
            {
                customer = new Customer(split[0],split[1],split[2],split[3]);
                System.out.print("Welcome back dear customer!");

                return customer;
            }
            else
            {
                System.out.println("Wrong password!");
                System.out.print("Enter 1 to try again\n2 to create new account: ");
                choice = Main.takingInput(1,2);
                if (choice == 1)
                {
                    customer = loginStandard(customer);
                }
                else
                {
                    customer = createStandard(customer);
                }
            }
        }
        //If id not found.
        else
        {
            System.out.print("Account of id "+id+
                    " does not exist!\nEnter 1 try again\n2 to create new account: ");
            choice = Main.takingInput(1,2);
            if (choice==1)
            {
                customer = loginStandard(customer);
            }
            else
            {
                customer = createStandard(customer);
            }
        }
        return customer;
    }

    private static Customer loginStudent(Customer customer)
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter user id: ");
        String id = input.nextLine();

        //First check if the given id exists in record.
        boolean found = false;
        String realPassword = "";
        int choice = 0;
        String[] split = new String[8];
        try{
            FileReader fr = new FileReader("Student Customers.txt");
            BufferedReader br = new BufferedReader(fr);
            String line = "";
            while ((line=br.readLine())!=null)
            {
                split = line.split(",");
                if (split[1].equals(id))
                {
                    //If found so store the password.
                    found = true;
                    realPassword = split[7];
                    break;
                }
            }
            br.close();
            fr.close();
        }
        catch (Exception e)
        {
            System.out.println("Error! "+e.getMessage());
        }
        //If id exists, check password
        if (found)
        {
            System.out.print("Enter password: ");
            String password = input.nextLine();
            if (password.equals(realPassword))
            {
                customer = new Student_Customer(split[0],split[1],split[2],split[3],split[4]
                        ,split[5],studentDiscount);
                System.out.print("Welcome back dear customer!");

                return customer;
            }
            else
            {
                System.out.println("Wrong password!");
                System.out.print("Enter 1 to try again\n2 to create new account: ");
                choice = Main.takingInput(1,2);
                if (choice == 1)
                {
                    customer = loginStudent(customer);
                }
                else
                {
                    customer = createStudent(customer);
                }
            }
        }
        //If id not found.
        else
        {
            System.out.print("Account of id "+id+
                    " does not exist!\nEnter 1 try again\n2 to create new account: ");
            choice = Main.takingInput(1,2);
            if (choice==1)
            {
                customer = loginStudent(customer);
            }
            else
            {
                customer = createStudent(customer);
            }
        }
        return customer;
    }

    private static Customer loginMember(Customer customer){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter user id: ");
        String id = input.nextLine();

        //First check if the given id exists in record.
        boolean found = false;
        String realPassword = "";
        int choice = 0;
        String[] split = new String[8];
        try{
            FileReader fr = new FileReader("Member Customers.txt");
            BufferedReader br = new BufferedReader(fr);
            String line = "";
            while ((line=br.readLine())!=null)
            {
                split = line.split(",");
                if (split[1].equals(id))
                {
                    //If found so store the password.
                    found = true;
                    realPassword = split[7];
                    break;
                }
            }
            br.close();
            fr.close();
        }
        catch (Exception e)
        {
            System.out.println("Error! "+e.getMessage());
        }
        //If id exists, check password
        if (found)
        {
            System.out.print("Enter password: ");
            String password = input.nextLine();
            if (password.equals(realPassword))
            {
                customer = new Member_Customer(split[0],split[1],split[2],split[3],split[4]
                        ,split[5],Double.parseDouble(split[6]));
                System.out.print("Welcome back dear customer!");

                return customer;
            }
            else
            {
                System.out.println("Wrong password!");
                System.out.print("Enter 1 to try again\n2 to create new account: ");
                choice = Main.takingInput(1,2);
                if (choice == 1)
                {
                    customer = loginMember(customer);
                }
                else
                {
                    customer = createMember(customer);
                }
            }
        }
        //If id not found.
        else
        {
            System.out.print("Account of id "+id+
                    " does not exist!\nEnter 1 try again\n2 to create new account: ");
            choice = Main.takingInput(1,2);
            if (choice==1)
            {
                customer = loginMember(customer);
            }
            else
            {
                customer = createMember(customer);
            }
        }
        return customer;
    }

    public static Customer createNewAccount(Customer customer)
    {
        //System.out.print("Choose customer type: \n1-Standard\n2-Member\n3-Student: ");
        int choice =  askingCustomerType();
        if (choice == 1)
        {
            customer = createStandard(customer);
        }
        else if (choice==2)
        {
            customer = createStudent(customer);
        }
        else
        {
            customer = createMember(customer);
        }
        return customer;
    }
    private static Customer createStandard(Customer customer){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter user id: ");
        String userId = input.nextLine();
        //Before creating new account, check if the id is already in use.
        try{
            FileReader fr = new FileReader("Standard Customers.txt");
            BufferedReader br = new BufferedReader(fr);
            boolean isTaken = checkingIfIdIsTaken(br,userId);
            br.close();
            fr.close();
            if (isTaken){
                //If id is already in use, cannot use it.
                System.out.println("The id '"+userId+"' is already in use! Try any other.");
                customer = createStandard(customer);
            }
            else {
                //If id was not in use, take other data to creat customer.
                System.out.print("Enter your name: ");
                String name = input.nextLine();
                System.out.print("Enter delivery address: ");
                String address = input.nextLine();
                System.out.print("Enter phone number: ");
                String phoneNum = input.nextLine();
                System.out.print("Enter password for your account: ");
                String password = input.nextLine();
                customer = new Customer(name,userId,address,phoneNum);
                try{
                    //Write to file
                    FileWriter fw = new FileWriter("Standard Customers.txt",true);
                    fw.write(name+","+userId+","+address+","+phoneNum+","+password+"\n");
                    fw.close();

                }
                catch (Exception e){
                    System.out.println("Error! "+e.getMessage());
                }
            }
            br.close();
            fr.close();
        }
        catch (Exception e){
            System.out.println("Error! "+e.getMessage());
        }
        return customer;
    }
    private static Customer createStudent(Customer customer)
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter user id: ");
        String userId = input.nextLine();
        //Before creating new account, check if the id is already in use.
        try{
            FileReader fr = new FileReader("Student Customers.txt");
            BufferedReader br = new BufferedReader(fr);
            boolean isTaken = checkingIfIdIsTaken(br,userId);
            br.close();
            fr.close();
            if (isTaken){
                //If id is already in use, cannot use it.
                System.out.println("The id '"+userId+"' is already in use! Try any other.");
                customer = createStudent(customer);
            }
            else {
                //If id was not in use, take other data to creat customer.
                System.out.print("Enter your name: ");
                String name = input.nextLine();
                System.out.print("Enter delivery address: ");
                String address = input.nextLine();
                System.out.print("Enter phone number: ");
                String phoneNum = input.nextLine();
                System.out.print("Enter your institute name: ");
                String institute = input.nextLine();
                System.out.print("Enter your student id: ");
                String stdId = input.nextLine();
                System.out.print("Enter password for your account: ");
                String password = input.nextLine();
                customer = new Student_Customer(name,userId,address,phoneNum,institute
                        ,stdId,studentDiscount);
                try
                {
                    //Write to file
                    FileWriter fw = new FileWriter("Student Customers.txt",true);
                    fw.write(name+","+userId+","+address+","+phoneNum+","
                            +institute+","+stdId+","+studentDiscount+","+password+"\n");
                    fw.close();

                }
                catch (Exception e){
                    System.out.println("Error! "+e.getMessage());
                }
            }
            br.close();
            fr.close();
        }
        catch (Exception e){
            System.out.println("Error! "+e.getMessage());
        }
        return customer;
    }
    private static Customer createMember(Customer customer)
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter user id: ");
        String userId = input.nextLine();
        //Before creating new account, check if the id is already in use.
        try{
            FileReader fr = new FileReader("Student Customers.txt");
            BufferedReader br = new BufferedReader(fr);
            boolean isTaken = checkingIfIdIsTaken(br,userId);
            br.close();
            fr.close();
            if (isTaken){
                //If id is already in use, cannot use it.
                System.out.println("The id '"+userId+"' is already in use! Try any other.");
                customer = createMember(customer);
            }
            else
            {
                //If id was not in use, take other data to creat customer.
                System.out.print("Enter your name: ");
                String name = input.nextLine();
                System.out.print("Enter delivery address: ");
                String address = input.nextLine();
                System.out.print("Enter phone number: ");
                String phoneNum = input.nextLine();
                String membershipType = "Gold";
                double discount = goldMemberDiscount;
                System.out.print("Choose your membership type\n1-Gold (PKR 5000 monthly fee)" +
                        "\n2-Platinum (PKR 10000 monthly fee): ");
                int choice = Main.takingInput(1,2);
                if (choice == 2)
                {
                    membershipType = "Platinum";
                    discount = platinumMemberDiscount;
                }

                System.out.print("Enter your membership id: ");
                String memId = input.nextLine();
                System.out.print("Enter password for your account: ");
                String password = input.nextLine();

                customer = new Member_Customer(name, userId, address,
                        phoneNum, membershipType, memId, discount);

                try
                {
                    //Write to file
                    FileWriter fw = new FileWriter("Member Customers.txt",true);
                    fw.write(name+","+userId+","+address+","+phoneNum+","
                            +membershipType+","+memId+","+discount+","+password+"\n");
                    fw.close();

                }
                catch (Exception e){
                    System.out.println("Error! "+e.getMessage());
                }
            }
            br.close();
            fr.close();
        }
        catch (Exception e){
            System.out.println("Error! "+e.getMessage());
        }
        return customer;
    }

}
