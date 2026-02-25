package com.waste.dao;

import com.waste.bean.Pickup;
import com.waste.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class PickupDAO {

    public void save(Pickup p) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.persist(p);
        tx.commit();
        session.close();
    }
}