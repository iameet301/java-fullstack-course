package com.entity;

import org.hibernate.annotations.NamedNativeQuery;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Human extends Person {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String department;
    private int salary;
}