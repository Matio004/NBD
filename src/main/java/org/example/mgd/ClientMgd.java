package org.example.mgd;

import org.bson.codecs.pojo.annotations.BsonCreator;
import org.bson.codecs.pojo.annotations.BsonProperty;

public class ClientMgd {
    @BsonProperty("id")
    private long id;
    @BsonProperty("firstName")
    private String firstName;

    @BsonProperty("lastName")
    private String lastName;

    @BsonProperty("email")
    private String email;

    @BsonProperty("phoneNumber")
    private String phoneNumber;

    @BsonProperty("countRequests")
    private int countRequests = 0;

    @BsonCreator
    public ClientMgd(
            @BsonProperty("id") long id,
            @BsonProperty("firstName") String firstName,
            @BsonProperty("lastName") String lastName,
            @BsonProperty("email") String email,
            @BsonProperty("phoneNumber") String phoneNumber,
            @BsonProperty("countRequests") int countRequests
    ) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.countRequests = countRequests;
    }

    @Override
    public String toString() {
        return "ClientMgd{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", countRequests=" + countRequests +
                '}';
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

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setCountRequests(int countRequests) {
        this.countRequests = countRequests;
    }
}
