package service;

import model.AgentModel;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface AgentService extends Remote {
    boolean saveAgent(AgentModel agent) throws RemoteException;
    boolean updateAgent(AgentModel agent) throws RemoteException;
    boolean deleteAgent(int agentId) throws RemoteException;
    AgentModel getAgentById(int agentId) throws RemoteException;
    List<AgentModel> getAllAgents() throws RemoteException;
    AgentModel authenticateAgent(String name, String password) throws RemoteException;
}
