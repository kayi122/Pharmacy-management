package dao;

import model.AgentModel;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.Query;
import org.hibernate.cfg.Configuration;
import java.util.List;

public class AgentDao {
    private SessionFactory sessionFactory;
    
    public AgentDao() {
        try {
            sessionFactory = new Configuration().configure().buildSessionFactory();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public boolean saveAgent(AgentModel agent) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            session.save(agent);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        } finally {
            if (session != null) session.close();
        }
    }
    
    public boolean updateAgent(AgentModel agent) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            session.update(agent);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        } finally {
            if (session != null) session.close();
        }
    }
    
    public boolean deleteAgent(int agentId) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            AgentModel agent = (AgentModel) session.get(AgentModel.class, agentId);
            if (agent != null) {
                session.delete(agent);
                transaction.commit();
                return true;
            }
            return false;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        } finally {
            if (session != null) session.close();
        }
    }
    
    public AgentModel getAgentById(int agentId) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            return (AgentModel) session.get(AgentModel.class, agentId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (session != null) session.close();
        }
    }
    
    @SuppressWarnings("unchecked")
    public List<AgentModel> getAllAgents() {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery("FROM AgentModel");
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (session != null) session.close();
        }
    }
    
    public AgentModel authenticateAgent(String name, String password) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery("FROM AgentModel WHERE Aname = :name AND Apassword = :password");
            query.setParameter("name", name);
            query.setParameter("password", password);
            return (AgentModel) query.uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (session != null) session.close();
        }
    }
}