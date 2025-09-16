package service.impl;

import dao.PatientDao;
import model.PatientModel;
import service.PatientService;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;

public class PatientServiceImpl extends UnicastRemoteObject implements PatientService {
    private PatientDao patientDao;
    
    public PatientServiceImpl() throws RemoteException {
        super();
        this.patientDao = new PatientDao();
    }
    
    @Override
    public boolean savePatient(PatientModel patient) throws RemoteException {
        try {
            return patientDao.savePatient(patient);
        } catch (Exception e) {
            throw new RemoteException("Error saving patient", e);
        }
    }
    
    @Override
    public boolean updatePatient(PatientModel patient) throws RemoteException {
        try {
            return patientDao.updatePatient(patient);
        } catch (Exception e) {
            throw new RemoteException("Error updating patient", e);
        }
    }
    
    @Override
    public boolean deletePatient(int patientId) throws RemoteException {
        try {
            return patientDao.deletePatient(patientId);
        } catch (Exception e) {
            throw new RemoteException("Error deleting patient", e);
        }
    }
    
    @Override
    public PatientModel getPatientById(int patientId) throws RemoteException {
        try {
            return patientDao.getPatientById(patientId);
        } catch (Exception e) {
            throw new RemoteException("Error retrieving patient", e);
        }
    }
    
    @Override
    public List<PatientModel> getAllPatients() throws RemoteException {
        try {
            return patientDao.getAllPatients();
        } catch (Exception e) {
            throw new RemoteException("Error retrieving all patients", e);
        }
    }
    
    @Override
    public List<PatientModel> searchPatientsByName(String name) throws RemoteException {
        try {
            return patientDao.searchPatientsByName(name);
        } catch (Exception e) {
            throw new RemoteException("Error searching patients", e);
        }
    }
}