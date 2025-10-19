package org.example.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "Client")
@Access(AccessType.FIELD)
public class Client extends AbstractEntity {
    @Id
    @Column(name = "clientId")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "firstName")
    private String firstName;

    @Column(name = "lastName")
    private String lastName;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "phoneNumber", unique = true)
    private String phoneNumber;

    @Column(name = "countRequests")
    private int countRequests = 0;

    @OneToMany(
            mappedBy = "client",
            fetch = FetchType.LAZY
    )
    private List<ServiceRequest> serviceRequests;

    @Override
    public String toString() {
        return "Client{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", countRequests=" + countRequests +
                ", serviceRequests=" + serviceRequests +
                '}';
    }

    public Client() {

    }

    public Client(String firstName, String lastName, String email, String phoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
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
