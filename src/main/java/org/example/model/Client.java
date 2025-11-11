package org.example.model;


public class Client {
    private long id;

    private String firstName;

    private String lastName;

    private String email;

    private String phoneNumber;

    private int countRequests = 0;

    @Override
    public String toString() {
        return "Client{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", countRequests=" + countRequests +
                '}';
    }

    public Client() {

    }

    public Client(
            long id,
            String firstName,
            String lastName,
            String email,
            String phoneNumber,
            int countRequests
    ) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.countRequests = countRequests;
    }

    public long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public int getCountRequests() {
        return countRequests;
    }

    public void newRequest() {
        countRequests++;
    }

    public void removeRequest() {
        countRequests--;
    }
}
