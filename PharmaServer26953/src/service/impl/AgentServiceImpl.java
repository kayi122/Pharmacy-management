package service.impl;

import dao.AgentDao;
import model.AgentModel;
import service.AgentService;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;

public class AgentServiceImpl extends UnicastRemoteObject implements AgentService {
    private AgentDao agentDao;
    
    public AgentServiceImpl() throws RemoteException {
        super();
        this.agentDao = new AgentDao();
    }
    
    @Override
    public boolean saveAgent(AgentModel agent) throws RemoteException {
        try {
            return agentDao.saveAgent(agent);
        } catch (Exception e) {
            throw new RemoteException("Error saving agent", e);
        }
    }
    
    @Override
    public boolean updateAgent(AgentModel agent) throws RemoteException {
        try {
            return agentDao.updateAgent(agent);
        } catch (Exception e) {
            throw new RemoteException("Error updating agent", e);
        }
    }
    
    @Override
    public boolean deleteAgent(int agentId) throws RemoteException {
        try {
            return agentDao.deleteAgent(agentId);
        } catch (Exception e) {
            throw new RemoteException("Error deleting agent", e);
        }
    }
    
    @Override
    public AgentModel getAgentById(int agentId) throws RemoteException {
        try {
            return agentDao.getAgentById(agentId);
        } catch (Exception e) {
            throw new RemoteException("Error retrieving agent", e);
        }
    }
    
    @Override
    public List<AgentModel> getAllAgents() throws RemoteException {
        try {
            return agentDao.getAllAgents();
        } catch (Exception e) {
            throw new RemoteException("Error retrieving all agents", e);
        }
    }
    
    @Override
    public AgentModel authenticateAgent(String name, String password) throws RemoteException {
        try {
            return agentDao.authenticateAgent(name, password);
        } catch (Exception e) {
            throw new RemoteException("Error authenticating agent", e);
        }
    }
}