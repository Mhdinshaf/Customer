package edu.icet.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class Customer {

    private String custID;
    private String custTitle;
    private String custName;
    private Date dob;
    private Double salary;
    private String custAddress;
    private String city;
    private String province;
    private String postalCode;
}
