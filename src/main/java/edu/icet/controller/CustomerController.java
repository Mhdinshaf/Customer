package edu.icet.controller;

import edu.icet.model.Customer;
import edu.icet.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import java.util.List;

@RestController
public class CustomerController {

    @Autowired
    CustomerService customerService;

    @GetMapping("/name")
    public List<String> getName(){
        return  customerService.getName();
    }

    @PostMapping("/add-customer")
    public void addCustomerName(@RequestBody String name){
        customerService.addCustomerName(name);
    }

    @GetMapping("/get-all")
    public  List<Customer> getAllObj(){
        return  customerService.getAll();
    }

    @PostMapping("/add-customers")
    public  void   addCustomerObj(@RequestBody Customer customer){
        customerService.addCustomer(customer);
    }
}
