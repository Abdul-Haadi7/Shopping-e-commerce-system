public abstract class User
{
    private String userName,userId;

    public User()
    {
        this.userName = "---";
        this.userId = "---";
    }

    public User(String userName, String userId)
    {
        this.userName = userName;
        this.userId = userId;
    }

    public abstract void showDetails();
    public abstract void greet();

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserId() {
        return userId;
    }
    public void setUserId(String userId) {
        this.userId = userId;
    }
}
