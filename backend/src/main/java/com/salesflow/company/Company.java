package com.salesflow.company;

import jakarta.persistence.*;
import org.hibernate.annotations.Generated;

import java.time.Instant;

@Entity
@Table(name = "companies")

public class Company {

    private static final int MAX_NAME_LENGTH = 150;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "name", nullable = false,
            length = MAX_NAME_LENGTH)
    private String name;

    @Generated
    @Column(name = "created_at", nullable = false,
            insertable = false, updatable = false)
    private Instant createdAt;

    protected Company() {
    }

    public void changeName(String name){
        if (name==null || name.isBlank()){
            throw new IllegalArgumentException(
                    "Company name cannot be empty"
            );
        }

        if (name.length()>MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(
                    "Company name cannot be longer " + MAX_NAME_LENGTH
            );
        }

        this.name = name;
    }

    public Company(String name){
        changeName(name);
    }


    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

}





