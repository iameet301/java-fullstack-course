package com.entity;

import jakarta.persistence.*;

@Entity
public class President {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int presidentId;

    private String presidentName;

    public int getPresidentId() {
        return presidentId;
    }

    public void setPresidentId(int presidentId) {
        this.presidentId = presidentId;
    }

    public String getPresidentName() {
        return presidentName;
    }

    public void setPresidentName(String presidentName) {
        this.presidentName = presidentName;
    }
}
