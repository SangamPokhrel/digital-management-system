package model;

public class Admin extends User {

    public Admin(int id, String username, String role) {
        super(id, username, role);
    }

    @Override
    public void performDailyTask() {
        System.out.println("Admin managing system");
    }
}