package com.example.dao.impl;

import com.example.dao.OrderDAO;
import com.example.entity.Order;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class OrderDAOImpl implements OrderDAO {

    public String saveOrder(Order order) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(order);

        tx.commit();
        session.close();

        return "Order Saved";
    }

    public String updateOrder(Order order) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.merge(order);

        tx.commit();
        session.close();

        return "Order Updated";
    }

    public String deleteOrderById(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Order o = session.get(Order.class,id);
        session.remove(o);

        tx.commit();
        session.close();

        return "Order Deleted";
    }

    public Order getOrderById(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        return session.get(Order.class,id);
    }
}