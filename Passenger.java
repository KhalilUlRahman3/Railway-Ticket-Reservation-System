package railway;

public class Passenger extends User {

    private String phone;

    public Passenger(int userId, String name, String phone) {
        super(userId, name);
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Passenger");
    }
}
