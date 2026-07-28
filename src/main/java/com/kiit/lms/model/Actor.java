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
@Data
@Entity
public class Actor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ano;
    private String amame;
    private int age;

    @ManyToMany(cascade = CascadeType.ALL,fetch = FetchType.LAZY)
       @JoinTable(name = "imdb",
       joinColumns = @JoinColumn(name = "fkano"),
               inverseJoinColumns = @JoinColumn(name = "fkmno"))
    List<Movie> portfolio;

}
