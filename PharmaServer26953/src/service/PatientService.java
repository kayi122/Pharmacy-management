package service;

import model.PatientModel;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface PatientService extends Remote {
    boolean savePatient(PatientModel patient) throws RemoteException;
    boolean updatePatient(PatientModel patient) throws RemoteException;
    boolean deletePatient(int patientId) throws RemoteException;
    PatientModel getPatientById(int patientId) throws RemoteException;
    List<PatientModel> getAllPatients() throws RemoteException;
    List<PatientModel> searchPatientsByName(String name) throws RemoteException;
}