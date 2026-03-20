package model;

public class Staff extends User {

    public Staff(int id, String username, String role) {
        super(id, username, role);
    }

    @Override
    public void performDailyTask() {
        System.out.println("Staff processing orders");
    }
}