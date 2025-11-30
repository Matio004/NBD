package org.example.redis;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;

public class ClientRedis {
    @JsonbProperty("id")
    private long id;
    @JsonbProperty("firstName")
    private String firstName;

    @JsonbProperty("lastName")
    private String lastName;

    @JsonbProperty("email")
    private String email;

    @JsonbProperty("phoneNumber")
    private String phoneNumber;

    @JsonbProperty("countRequests")
    private int countRequests = 0;

    @JsonbCreator
    public ClientRedis(
            @JsonbProperty("id") long id,
            @JsonbProperty("firstName") String firstName,
            @JsonbProperty("lastName") String lastName,
            @JsonbProperty("email") String email,
            @JsonbProperty("phoneNumber") String phoneNumber,
            @JsonbProperty("countRequests") int countRequests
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
