package com.kiit.lms.model;

import javax.persistence.Embeddable;

@Embeddable
public class Address {
    private  int housno;
    private String city;
    private int pincode;
}
