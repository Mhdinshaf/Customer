package edu.icet.service;


import edu.icet.model.Customer;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService {

ArrayList<String> customerList=new ArrayList<>();
ArrayList<Customer> customerArrayList=new ArrayList<>();


    public List<String> getName(){
        return customerList;
    }

    public void addCustomerName(String name) {
        customerList.add(name);

    }

    public List<Customer> getAll(){
        return customerArrayList;
    }

    public void addCustomer(Customer customer){
        customerArrayList.add(customer);
    }
}
