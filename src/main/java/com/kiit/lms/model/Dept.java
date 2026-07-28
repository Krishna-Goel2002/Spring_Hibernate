package com.kiit.lms.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data // include setter, getter and to string
@Entity
public class Dept {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int dno;
    private String dname;
    private String city;

    @OneToMany(cascade = CascadeType.ALL ,fetch = FetchType.LAZY)
            @JoinColumn(name = "fkdno",referencedColumnName = "dno")
    List<Employee> employees;
}
