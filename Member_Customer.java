import java.io.BufferedWriter;
import java.io.FileWriter;

public class Member_Customer extends Customer implements Payment
{
    private String membershipType, membershipId;
    private double discountPercentage;

    public Member_Customer()
    {
        this.membershipType = "---";
        this.membershipId = "---";
        this.discountPercentage = 0;
    }

    public Member_Customer(String userName, String userId, String deliveryAddress,
                           String phoneNumber, String membershipType,
                           String membershipId, double discountPercentage) {
        super(userName, userId, deliveryAddress, phoneNumber);
        this.membershipType = membershipType;
        this.membershipId = membershipId;
        this.discountPercentage = discountPercentage;
    }

    public void greet()
    {
        System.out.println("Welcome member customer "+this.getUserName()+"!");
    }
    public void showDetails()
    {
        super.showDetails();
        System.out.println("\nMembership type: "+this.membershipType+", Membership id: "+this.membershipId);
        System.out.println("Discount percentage: "+this.discountPercentage);
    }

    @Override
    public double applyDiscount(double total)
    {
        System.out.println(discountPercentage+"% discount applied!");
        return total - ((total/100)*discountPercentage);
    }

    @Override
    public void askingPaymentType()
    {
        System.out.print("Choose payment type\n1-Cash on delivery\n2-Credit card\n3-Member customer wallet: ");
        int paymentType = Main.takingInput(1,3);
        System.out.println("Thank you!");
    }
}
