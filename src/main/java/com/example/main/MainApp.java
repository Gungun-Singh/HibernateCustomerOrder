package com.example.main;

import com.example.dao.CustomerDAO;
import com.example.dao.impl.CustomerDAOImpl;
import com.example.entity.Customer;
import com.example.entity.Order;

import java.time.LocalDate;

public class MainApp {

    public static void main(String[] args) {

        CustomerDAO dao = new CustomerDAOImpl();

        Order order = new Order();
        order.setOrderNumber("ORD101");
        order.setProductName("Laptop");
        order.setQuantity(1);
        order.setPrice(70000);
        order.setOrderDate(LocalDate.now());

        Customer customer = new Customer();
        customer.setCustomerName("Rahul");
        customer.setEmail("rahul@gmail.com");
        customer.setGender("Male");
        customer.setPhone(9876543210L);
        customer.setRegistrationDate(LocalDate.now());

        customer.setOrder(order);

        dao.saveCustomer(customer);
    }
}