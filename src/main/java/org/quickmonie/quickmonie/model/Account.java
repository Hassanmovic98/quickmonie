package org.quickmonie.quickmonie.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Account {
    @Id
    @GeneratedValue
    private String id;
    private String firstName;
    private String lastName;

}
