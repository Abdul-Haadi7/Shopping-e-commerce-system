public class Student_Customer extends Customer implements Payment
{
    private String instituteName,studentId;
    private double studentDiscount;

    public Student_Customer()
    {
        this.instituteName = "---";
        this.studentId = "---";
        this.studentDiscount = 0;
    }

    public Student_Customer(String userName, String userId, String deliveryAddress,
                            String phoneNumber, String instituteName, String studentId,
                            double studentDiscount) {
        super(userName, userId, deliveryAddress, phoneNumber);
        this.instituteName = instituteName;
        this.studentId = studentId;
        this.studentDiscount = studentDiscount;
    }

    public String getInstituteName() {
        return instituteName;
    }

    public void setInstituteName(String instituteName) {
        this.instituteName = instituteName;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public double getStudentDiscount() {
        return studentDiscount;
    }

    public void setStudentDiscount(double studentDiscount) {
        this.studentDiscount = studentDiscount;
    }

    public void greet()
    {
        System.out.println("Welcome student customer "+this.getUserName()+"!");
    }
    public void showDetails()
    {
        super.showDetails();
        System.out.println("\nInstitute name: "+this.instituteName+", Student id: "+this.studentId);
        System.out.println("Student discount percentage: "+this.studentDiscount);
    }

    @Override
    public double applyDiscount(double total)
    {
        System.out.println(studentDiscount+"% discount applied!");
        return total - ((total/100)*studentDiscount);
    }

    @Override
    public void askingPaymentType()
    {
        System.out.print("Choose payment type\n1-Cash on delivery\n2-Credit card\n3-Student wallet: ");
        int paymentType = Main.takingInput(1,3);
        System.out.println("Thank you!");
    }
}
