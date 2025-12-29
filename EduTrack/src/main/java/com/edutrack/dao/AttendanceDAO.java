package com.edutrack.dao;

import com.edutrack.entity.Attendance;
import com.edutrack.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class AttendanceDAO {
    
    public void save(Attendance attendance) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(attendance);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException("Error saving attendance: " + e.getMessage());
        }
    }
    
    public Attendance findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Attendance.class, id);
        } catch (Exception e) {
            throw new RuntimeException("Error finding attendance: " + e.getMessage());
        }
    }
    
    public List<Attendance> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Attendance> query = session.createQuery("FROM Attendance a JOIN FETCH a.student JOIN FETCH a.course", Attendance.class);
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException("Error retrieving attendance: " + e.getMessage());
        }
    }
    
    public void update(Attendance attendance) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(attendance);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException("Error updating attendance: " + e.getMessage());
        }
    }
    
    public void delete(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Attendance attendance = session.get(Attendance.class, id);
            if (attendance != null) {
                session.delete(attendance);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException("Error deleting attendance: " + e.getMessage());
        }
    }
}