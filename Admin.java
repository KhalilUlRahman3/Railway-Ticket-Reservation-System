package railway;

public class Admin extends User {

    public Admin(int userId, String name) {
        super(userId, name);
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Administrator");
    }
}
