package com.kiit.lms.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data // include setter, getter and to string
@Entity
public class State {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int sno;

    private String sname;
    private String scapital;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
            @JoinColumn(name = "fkcmno",referencedColumnName = "cmno")
    CheifMinister cheifMinister;
}
