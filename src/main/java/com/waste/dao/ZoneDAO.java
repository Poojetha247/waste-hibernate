package com.waste.dao;

import com.waste.bean.Zone;
import com.waste.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ZoneDAO {

    public void save(Zone zone) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.persist(zone);
        tx.commit();
        session.close();
    }

    public Zone findZone(String id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Zone z = session.get(Zone.class, id);
        session.close();
        return z;
    }
}