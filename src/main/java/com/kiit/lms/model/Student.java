package com.kiit.lms.model;



import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import javax.persistence.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data

@Cacheable
@Entity
@Cache(usage = CacheConcurrencyStrategy.READ_ONLY)
//@Table(name="mystudent")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int rno;

   // @Column(name="studentName")
    private String sname;
    private double per;

  //  Address address;

    @Transient // DB will ignore this variable
    private int x;
}
