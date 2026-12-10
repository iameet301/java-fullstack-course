package com.entity;

import jakarta.persistence.Entity;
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
@Builder
@Entity
@NamedQueries({
    @NamedQuery(name = "getAllData", query = "from Studentoo"),
    @NamedQuery(name = "getById", query = "from Studentoo where id=1"),
    @NamedQuery(name = "updateName", query = "update Studentoo set city='thane' where id=1"),
    @NamedQuery(name = "deleteById", query = "delete from Studentoo where id=2")
})
public class Studentoo {

    @Id
    private int id;
    private String name;
    private String city;

}