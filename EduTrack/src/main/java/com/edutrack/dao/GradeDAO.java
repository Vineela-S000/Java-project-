package com.edutrack.dao;

import com.edutrack.entity.Grade;
import com.edutrack.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class GradeDAO {
    
    public void save(Grade grade) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(grade);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException("Error saving grade: " + e.getMessage());
        }
    }
    
    public Grade findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Grade.class, id);
        } catch (Exception e) {
            throw new RuntimeException("Error finding grade: " + e.getMessage());
        }
    }
    
    public List<Grade> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Grade> query = session.createQuery("FROM Grade g JOIN FETCH g.student JOIN FETCH g.course", Grade.class);
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException("Error retrieving grades: " + e.getMessage());
        }
    }
    
    public void update(Grade grade) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(grade);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException("Error updating grade: " + e.getMessage());
        }
    }
    
    public void delete(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Grade grade = session.get(Grade.class, id);
            if (grade != null) {
                session.delete(grade);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException("Error deleting grade: " + e.getMessage());
        }
    }
}