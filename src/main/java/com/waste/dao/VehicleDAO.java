package com.waste.dao;

import com.waste.bean.Vehicle;
import com.waste.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class VehicleDAO {

    public void save(Vehicle v) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.persist(v);
        tx.commit();
        session.close();
    }

    public Vehicle findVehicle(String id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Vehicle v = session.get(Vehicle.class, id);
        session.close();
        return v;
    }
}