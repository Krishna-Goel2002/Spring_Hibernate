package com.kiit.lms.model;

import lombok.*;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data // include setter, getter and to string
@Entity
public class CheifMinister {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int cmno;
    private String cmname;
    private int age;

}
