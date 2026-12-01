
public class StudentUser extends User {

    public StudentUser(int userId, String userName) {
        super(userId, userName);
    }

    @Override
    public void displayRole() {
        System.out.println("User Type: Student");
        System.out.println("User ID: " + getUserId());
        System.out.println("User Name: " + getUserName());
    }
}
