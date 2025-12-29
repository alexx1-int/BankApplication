package by.gornak.bankapp.model;

public class Client {

    private final int id;
    private String lastName;
    private String phone;

    public Client(int id, String lastName, String phone) {
        this.id = id;
        this.lastName = lastName;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhone() {
        return phone;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}